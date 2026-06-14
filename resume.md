# Resume du travail

## 1. Dependances necessaires dans IntelliJ IDEA

Le projet utilise Maven. Il n'est pas necessaire de telecharger les bibliotheques
une par une : Maven les telecharge automatiquement a partir du fichier `pom.xml`.

### Logiciels necessaires

- IntelliJ IDEA
- JDK Java 21
- Maven integre a IntelliJ IDEA

### Configuration dans IntelliJ

1. Ouvrir le dossier `I:\patrimoine-main` dans IntelliJ IDEA.
2. Aller dans `File > Project Structure > Project`.
3. Choisir Java 21 dans `SDK`.
4. Aller dans `Settings > Build, Execution, Deployment > Build Tools > Maven`.
5. Choisir `Bundled (Maven 3)` dans `Maven home path`.
6. Ouvrir le fichier `pom.xml`.
7. Cliquer sur `Load Maven Changes` si IntelliJ affiche cette option.

Maven telechargera notamment :

- JUnit 5 pour les tests ;
- Lombok ;
- Vaadin ;
- ANTLR ;
- XChart ;
- Mockito ;
- Spring Boot ;
- les autres bibliotheques declarees dans `pom.xml`.

Dans IntelliJ, verifier aussi que le plugin `Lombok` est active :

1. Aller dans `Settings > Plugins`.
2. Rechercher `Lombok`.
3. Installer ou activer le plugin si necessaire.
4. Aller dans `Settings > Build, Execution, Deployment > Compiler > Annotation Processors`.
5. Activer `Enable annotation processing`.

## 2. Commandes a executer dans le terminal PowerShell

Se placer dans le projet :

```powershell
cd I:\patrimoine-main
```

Verifier Java :

```powershell
java -version
```

La version attendue est Java 21.

Comme Maven n'est pas actuellement ajoute au `PATH`, utiliser le Maven integre a
IntelliJ :

```powershell
& 'C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.1\plugins\maven\lib\maven3\bin\mvn.cmd' -version
```

Executer uniquement les tests du projet Tahiana :

```powershell
& 'C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.1\plugins\maven\lib\maven3\bin\mvn.cmd' -Dtest=ProjetTahianaTest test
```

Executer tous les tests du projet :

```powershell
& 'C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.1\plugins\maven\lib\maven3\bin\mvn.cmd' test
```

Le resultat attendu est :

```text
BUILD SUCCESS
Failures: 0
Errors: 0
```

Si `mvn` est installe et ajoute au `PATH`, les commandes courtes sont :

```powershell
mvn -version
mvn -Dtest=ProjetTahianaTest test
mvn test
```

## 3. Fichier ajoute

Le fichier suivant a ete cree :

```text
src/test/java/school/hei/patrimoine/modele/ProjetTahianaTest.java
```

Il contient trois tests :

1. Le patrimoine initial de Tahiana vaut `500 000 Ar`.
2. Une depense de `100 000 Ar` fait passer le patrimoine a `400 000 Ar`.
3. Un compte de `300 000 Ar`, des especes de `100 000 Ar` et un ordinateur de
   `200 000 Ar` donnent un total de `600 000 Ar`.

## 4. Code ajoute

```java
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
```

## 5. Explication resumee

Le premier test construit une personne nommee Tahiana et un compte principal
contenant `500 000 Ar`. Il verifie la valeur initiale du patrimoine.

Le deuxieme test ajoute un flux d'argent negatif de `100 000 Ar` le 2 janvier
2024. La projection du patrimoine a cette date doit alors valoir `400 000 Ar`.

Le troisieme test cree trois possessions. Les comptes representent la tresorerie
et l'ordinateur est un materiel. Ces possessions sont placees directement dans
le patrimoine pour calculer leur valeur globale.

## 6. Resultats obtenus

- Test Tahiana : `3 tests`, `0 echec`, `0 erreur`.
- Suite complete : `311 tests`, `0 echec`, `0 erreur`.
- Resultat Maven : `BUILD SUCCESS`.
