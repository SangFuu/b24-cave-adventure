# Scénario — University B24 Cave Adventure

**Le jeu est en anglais** : noms des lieux, des objets, des personnages et tous les messages affichés.
Les documents de travail (ce fichier, les tâches) restent en français. Les commentaires du code aussi.

## L'histoire (texte affiché au lancement)

> It is 7 pm and building B24 is almost empty. Tomorrow is the OOP exam and you have not studied at all.
> Rumour has it the **exam paper** was left in the **professor's office**.
> Your mission: get it and walk out through the **hall**.

Le héros commence dans le `hall` (vide) avec **20 HP** et un sac (`bag`) de volume **10**.

## Noms utilisés dans le jeu

| Lieu (`GO`) | En français |  | Objet / perso | En français |
|---|---|---|---|---|
| `hall` | hall d'entrée |  | `badge` | badge |
| `corridor` | couloir |  | `coffee` | café |
| `cafeteria` | cafétéria |  | `mask` | masque |
| `amphitheater` | amphi |  | `postit` | post-it |
| `classroom` | salle de TP |  | `stapler` | agrafeuse |
| `stairs` | escalier |  | `redbull` | Red Bull |
| `basement` | sous-sol (la cave) |  | `exam` | sujet du partiel |
| `lab` | labo |  | `phd` | doctorant |
| `office` | bureau du prof |  | `guard` | vigile |
| `toilets` | toilettes |  |  |  |

## Les objets

| Objet | Où | Volume | Classe | Effet |
|---|---|---|---|---|
| `badge` | `classroom` | 1 | `Key` | Ouvre le bureau (il suffit de l'avoir dans le sac). |
| `coffee` | `cafeteria` | 2 | `Food` | `USE coffee` : +10 HP. **Ou** `USE coffee guard` : le vigile part avec, la sortie est libre. |
| `mask` | `toilets` | 1 | `Tool` | Protège de l'odeur (toilettes et sous-sol). |
| `postit` | `basement` | 1 | `SpellItem` | `USE postit` : « 2424 », la commande `CODE` apparaît. |
| `stapler` | `lab` | 3 | `Weapon` | `ATTACK` fait 10 dégâts au lieu de 4. |
| `redbull` | `lab` | 1 | `SpellItem` | `USE redbull` : la commande `HEAL` apparaît (+15 HP, une seule fois, puis elle disparaît). |
| `exam` | `office` | 2 | `Tool` | L'objectif. Le prendre déclenche l'alarme. |

`coffee`, `postit` et `redbull` disparaissent du sac quand on les utilise.

## Les personnages

| Qui | Où | HP | Comportement |
|---|---|---|---|
| `phd` (`Npc`) | `amphitheater` | — | `TALK phd` : *"The badge is in the classroom. And the guard never says no to a coffee."* |
| `guard` (`Enemy`) | **apparaît dans le `hall`** quand on prend l'`exam` | 30 | Bloque la sortie : pas de victoire tant qu'il est là. Il ne bouge pas. Riposte de 6 dégâts après chaque `ATTACK`, s'il est encore debout. |

## Où on prend des dégâts

- **Odeur** : entrer dans `toilets` ou `basement` → *"A disgusting smell grabs you by the throat... (-5 HP)"* (rien avec le `mask`).
- **Vigile** : -6 HP par riposte. Sans arme : 8 coups, 7 ripostes (42 dégâts), mort assurée. Avec le `stapler` : 3 coups, 2 ripostes, -12 HP.

## Où on se soigne

- `USE coffee` : +10 HP.
- `HEAL` (après le `redbull`) : +15 HP, une fois.
- Les HP ne dépassent jamais 20.

## Les commandes au fil de la partie

| Moment | Commandes disponibles |
|---|---|
| Début | `GO`, `LOOK`, `TAKE`, `DROP`, `USE`, `ATTACK`, `TALK`, `INVENTORY`, `HELP`, `QUIT` |
| Après `USE postit` | `+ CODE` |
| Après `USE redbull` | `+ HEAL` (retirée après usage) |
| Bonus | `SAVE`, `LOAD`, `TIME` |

## Fin de partie

- **Victoire** : le héros est dans le `hall`, il a l'`exam`, et le `guard` n'est pas dans le hall → *"You got the exam paper! YOU WIN"*.
- **Défaite** : HP à 0 → *"GAME OVER"* ; ou `QUIT` ; ou (bonus) 10 minutes écoulées.

---

## Solution 1 — la ruse du café

```
                         -> hall                     HP 20
GO cafeteria
TAKE coffee
GO hall
GO corridor
GO classroom
TAKE badge
GO corridor
GO stairs
GO office                -> le badge ouvre la porte
TAKE exam                -> ALARM! The guard is now standing in the hall.
GO stairs
GO corridor
GO hall                  -> le vigile bloque la sortie
USE coffee guard         -> il part avec le café
                         -> YOU WIN
```

## Solution 2 — le combat (par le sous-sol)

```
GO corridor
GO toilets               -> odeur : -5 HP            HP 15
TAKE mask
GO corridor
GO classroom
TAKE badge
GO corridor
GO stairs
GO basement              -> le masque protège (sens unique : pas de retour par l'escalier)
TAKE postit
USE postit               -> nouvelle commande : CODE
CODE 2424
GO lab
TAKE stapler
TAKE redbull
USE redbull              -> nouvelle commande : HEAL
GO corridor              -> porte coupe-feu (sens unique)
GO stairs
GO office
TAKE exam                -> ALARM!
GO stairs
GO corridor
GO hall
HEAL                     -> +15 HP (max 20)          HP 20
ATTACK guard             -> x3, 2 ripostes : -12 HP  HP 8
                         -> YOU WIN
```

## Pas de blocage possible

- Depuis le sous-sol (sens unique), le post-it donne toujours le code : le labo est toujours atteignable.
- La cafétéria est juste à côté du hall : même après l'alarme, on peut aller chercher le café.
- Si le café a été bu, il reste le combat avec l'agrafeuse (le sous-sol est accessible après l'alarme).
