# Carte — University B24 Cave Adventure

But du jeu : récupérer l'`exam` (le sujet du partiel) dans l'`office` du prof, puis ressortir par le `hall`.
Les noms de lieux sont en anglais : ce sont ceux que le joueur tape après `GO`. Tout le scénario : `docs/SCENARIO.md`.

## Lieux

| Nom (`GO`) | En français | Ce qu'on y trouve |
|---|---|---|
| `hall` | hall d'entrée | Départ et sortie. Le `guard` y apparaît quand on prend l'`exam`. |
| `corridor` | couloir du RDC | Carrefour du bâtiment. |
| `cafeteria` | cafétéria | `coffee` (soin, ou à donner au vigile). |
| `amphitheater` | amphi | Le `phd` (doctorant) donne des indices. |
| `classroom` | salle de TP | `badge`, oublié sous un clavier. |
| `stairs` | escalier | Une marche cassée mène au sous-sol. |
| `toilets` | toilettes | **Ça pue** (-5 HP à chaque entrée). `mask` sur le lavabo. |
| `basement` | sous-sol (la cave) | **Ça pue** (-5 HP). `postit` toujours lisible, il donne le code. |
| `lab` | labo | Fermé par un digicode. `stapler` (arme) et `redbull`. |
| `office` | bureau du prof | Fermé par badge. L'`exam` est ici. |

## Sorties

```
                     cafeteria
                       ^ |
                       | v
   [exit] <------ hall <----> corridor <----> amphitheater
                              ^ ^ ^  \
                toilets <-----/ | |   \----> classroom
                                | v
                              stairs ---(badge)---> office
                                |    ^                 |
               (one-way)        v    \-----------------/
                             basement
                                |
                             (code)
                                v
                               lab ---(one-way)---> corridor
```

| De | Vers | Type |
|---|---|---|
| `hall` | `corridor` | libre (double sens) |
| `hall` | `cafeteria` | libre (double sens) |
| `corridor` | `amphitheater` | libre (double sens) |
| `corridor` | `classroom` | libre (double sens) |
| `corridor` | `stairs` | libre (double sens) |
| `corridor` | `toilets` | libre (double sens) |
| `stairs` | `basement` | **sens unique** (marche cassée, on glisse) |
| `basement` | `lab` | **code secret** `2424` (sur le post-it) — `CodeExit` |
| `lab` | `corridor` | **sens unique** (porte coupe-feu) |
| `stairs` | `office` | **badge** — `LockedExit` |
| `office` | `stairs` | libre |

Chemin le plus court : `classroom` (badge) → `stairs` → `office` (exam) → `stairs` → `corridor` → `hall`.

## Règles

- **Anti-blocage** : depuis un lieu atteint par un sens unique (`basement`), il reste toujours une sortie atteignable (le post-it est toujours lisible, `USE postit` débloque `CODE`).
- **Lieux qui puent** : `toilets` et `basement` affichent *"A disgusting smell grabs you by the throat... (-5 HP)"*. Avec le `mask` dans le sac : *"Luckily, your mask protects you."* Technique : `StinkyLocation extends Location` redéfinit `onEnter(Hero h)` ; `GO` appelle `onEnter` à chaque arrivée.
