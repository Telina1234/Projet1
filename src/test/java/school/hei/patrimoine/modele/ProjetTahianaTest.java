package school.hei.patrimoine.modele;

import static java.time.Month.JANUARY;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static school.hei.patrimoine.modele.Argent.ariary;
import static school.hei.patrimoine.modele.Devise.MGA;

import java.time.LocalDate;
import java.util.Set;
import org.junit.jupiter.api.Test;
import school.hei.patrimoine.modele.possession.Compte;
import school.hei.patrimoine.modele.possession.FluxArgent;
import school.hei.patrimoine.modele.possession.Materiel;

class ProjetTahianaTest {

  private static final LocalDate DATE_DEPART = LocalDate.of(2024, JANUARY, 1);

  @Test
  void patrimoine_initial_de_tahiana_vaut_500_000_ariary() {
    var tahiana = new Personne("Tahiana");
    var comptePrincipal = new Compte("Compte principal", DATE_DEPART, ariary(500_000));
    var patrimoine =
        Patrimoine.of("Patrimoine de Tahiana", MGA, DATE_DEPART, tahiana, Set.of(comptePrincipal));

    assertEquals(ariary(500_000), patrimoine.getValeurComptable());
  }

  @Test
  void patrimoine_de_tahiana_vaut_400_000_ariary_apres_la_depense() {
    var tahiana = new Personne("Tahiana");
    var comptePrincipal = new Compte("Compte principal", DATE_DEPART, ariary(500_000));
    var dateDepense = DATE_DEPART.plusDays(1);
    var depense = new FluxArgent("Dépense", comptePrincipal, dateDepense, ariary(-100_000));
    var patrimoine =
        Patrimoine.of(
            "Patrimoine de Tahiana", MGA, DATE_DEPART, tahiana, Set.of(comptePrincipal, depense));

    var patrimoineApresDepense = patrimoine.projectionFuture(dateDepense);

    assertEquals(ariary(400_000), patrimoineApresDepense.getValeurComptable());
  }

  @Test
  void possessions_de_tahiana_valent_600_000_ariary_au_total() {
    var tahiana = new Personne("Tahiana");
    var compteBancaire = new Compte("Compte bancaire", DATE_DEPART, ariary(300_000));
    var especes = new Compte("Espèces", DATE_DEPART, ariary(100_000));
    var ordinateur = new Materiel("Ordinateur", DATE_DEPART, DATE_DEPART, ariary(200_000), 0);
    var patrimoine =
        Patrimoine.of(
            "Possessions de Tahiana",
            MGA,
            DATE_DEPART,
            tahiana,
            Set.of(compteBancaire, especes, ordinateur));

    assertEquals(ariary(600_000), patrimoine.getValeurComptable());
  }
}
