package com.alexgit95.lutin.service;

import com.alexgit95.lutin.domain.Cadeau;
import com.alexgit95.lutin.domain.Statut;
import com.alexgit95.lutin.domain.Utilisateur;
import com.alexgit95.lutin.repository.CadeauRepository;
import com.alexgit95.lutin.repository.ListeAchatRepository;
import com.alexgit95.lutin.repository.PartageRepository;
import com.alexgit95.lutin.repository.PersonneRepository;
import com.alexgit95.lutin.repository.TagRepository;
import com.alexgit95.lutin.repository.UtilisateurRepository;
import com.alexgit95.lutin.vue.VueListe;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.math.BigDecimal;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@ActiveProfiles("test")
class ArchivageListesTest {

    @Autowired ListeAchatService listesService;
    @Autowired PersonneService personnesService;
    @Autowired CadeauService cadeauxService;
    @Autowired PartageService partagesService;
    @Autowired DashboardService dashboard;
    @Autowired UtilisateurRepository utilisateurs;
    @Autowired ListeAchatRepository listes;
    @Autowired PersonneRepository personnes;
    @Autowired CadeauRepository cadeaux;
    @Autowired TagRepository tags;
    @Autowired PartageRepository partages;
    @MockitoBean UrlTitleService titres;

    private Long listeId;
    private Long mamanId;

    @BeforeEach
    void preparer() {
        nettoyer();
        for (String login : new String[]{"alice", "bob"}) {
            utilisateurs.saveAndFlush(new Utilisateur(login, "hash"));
        }
        listeId = listesService.creer("alice", "Noel").getId();
        mamanId = personnesService.creer(listeId, "alice", "Maman", new BigDecimal("100")).getId();
    }

    @AfterEach
    void nettoyer() {
        cadeaux.deleteAll();
        partages.deleteAll();
        tags.deleteAll();
        personnes.deleteAll();
        listes.deleteAll();
        utilisateurs.deleteAll();
    }

    private Cadeau ajouter(String nom, Statut statut) {
        Cadeau cadeau = cadeauxService.creer(listeId, "alice",
                new CadeauCommande(nom, null, new BigDecimal("10"), mamanId, false, false, Set.of(), null));
        cadeauxService.changerStatut(listeId, cadeau.getId(), "alice", statut);
        return cadeau;
    }

    @Test
    void listeVideNEstPasArchivable() {
        assertThat(listesService.peutEtreArchivee(listeId)).isFalse();
        assertThatThrownBy(() -> listesService.archiver(listeId, "alice"))
                .isInstanceOf(RequeteInvalideException.class);
    }

    @Test
    void cadeauNonRemisEmpecheLArchivage() {
        ajouter("A", Statut.REMIS);
        ajouter("B", Statut.LIVRE);

        assertThat(listesService.peutEtreArchivee(listeId)).isFalse();
        assertThatThrownBy(() -> listesService.archiver(listeId, "alice"))
                .isInstanceOf(RequeteInvalideException.class);
        assertThat(listes.findById(listeId).orElseThrow().estArchivee()).isFalse();
    }

    @Test
    void archiveEtDesarchiveQuandToutEstRemis() {
        ajouter("A", Statut.REMIS);
        ajouter("B", Statut.REMIS);

        assertThat(listesService.peutEtreArchivee(listeId)).isTrue();
        listesService.archiver(listeId, "alice");
        assertThat(listes.findById(listeId).orElseThrow().getArchiveeLe()).isNotNull();

        listesService.desarchiver(listeId, "alice");
        assertThat(listes.findById(listeId).orElseThrow().estArchivee()).isFalse();
    }

    @Test
    void seulLeProprietairePeutArchiver() {
        ajouter("A", Statut.REMIS);

        assertThatThrownBy(() -> listesService.archiver(listeId, "bob"))
                .isInstanceOf(AccessDeniedException.class);
        assertThatThrownBy(() -> listesService.desarchiver(listeId, "bob"))
                .isInstanceOf(AccessDeniedException.class);
    }

    @Test
    void listeArchiveeRefuseLesEcrituresDeCadeaux() {
        Cadeau cadeau = ajouter("A", Statut.REMIS);
        listesService.archiver(listeId, "alice");
        CadeauCommande commande = new CadeauCommande("B", null, null, mamanId, false, false, Set.of(), null);

        assertThatThrownBy(() -> cadeauxService.creer(listeId, "alice", commande))
                .isInstanceOf(RequeteInvalideException.class);
        assertThatThrownBy(() -> cadeauxService.modifier(listeId, cadeau.getId(), "alice", commande))
                .isInstanceOf(RequeteInvalideException.class);
        assertThatThrownBy(() -> cadeauxService.supprimer(listeId, cadeau.getId(), "alice"))
                .isInstanceOf(RequeteInvalideException.class);
        assertThatThrownBy(() -> cadeauxService.changerStatut(listeId, cadeau.getId(), "alice", Statut.A_ACHETER))
                .isInstanceOf(RequeteInvalideException.class);
        assertThat(cadeaux.countByListeId(listeId)).isEqualTo(1);
    }

    @Test
    void renommageRestePossibleSurListeArchivee() {
        ajouter("A", Statut.REMIS);
        listesService.archiver(listeId, "alice");

        listesService.renommer(listeId, "alice", "Noel 2026");

        assertThat(listes.findById(listeId).orElseThrow().getNom()).isEqualTo("Noel 2026");
    }

    @Test
    void separeLesListesEnCoursEtLesArchives() {
        Long autre = listesService.creer("alice", "Anniversaire").getId();
        ajouter("A", Statut.REMIS);
        listesService.archiver(listeId, "alice");

        assertThat(listesService.mesListes("alice")).extracting(ListeAchatService.ListeResume::id)
                .containsExactly(autre);
        assertThat(listesService.mesListesArchivees("alice")).extracting(ListeAchatService.ListeResume::id)
                .containsExactly(listeId);
    }

    @Test
    void lecteurNeVoitPlusLaListeArchiveeEtLaRetrouveAuDesarchivage() {
        ajouter("A", Statut.REMIS);
        partagesService.partager(listeId, "alice", "bob");
        assertThat(listesService.listesPartagees("bob")).hasSize(1);

        listesService.archiver(listeId, "alice");

        assertThat(listesService.listesPartagees("bob")).isEmpty();
        assertThatThrownBy(() -> dashboard.construire(listeId, "bob", null, 0))
                .isInstanceOf(AccessDeniedException.class);
        assertThat(dashboard.construire(listeId, "alice", null, 0).archivee()).isTrue();

        listesService.desarchiver(listeId, "alice");

        assertThat(listesService.listesPartagees("bob")).hasSize(1);
        assertThat(dashboard.construire(listeId, "bob", null, 0)).isNotNull();
    }

    @Test
    void vueIndiqueLArchivabilitePourLeProprietaire() {
        ajouter("A", Statut.REMIS);

        VueListe vue = dashboard.construire(listeId, "alice", null, 0);
        assertThat(vue.archivable()).isTrue();
        assertThat(vue.archivee()).isFalse();

        ajouter("B", Statut.COMMANDE);
        assertThat(dashboard.construire(listeId, "alice", null, 0).archivable()).isFalse();
    }
}
