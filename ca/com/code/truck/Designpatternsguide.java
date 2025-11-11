/**
 * GUIDE DE RÉFÉRENCE RAPIDE - DESIGN PATTERNS ET SOLID
 * =====================================================
 * Un aperçu rapide de tous les patterns avec leurs cas d'usage
 */

/*
===============================================================================
PRINCIPES SOLID
===============================================================================

1. SINGLE RESPONSIBILITY PRINCIPLE (SRP)
   - Une classe = une seule responsabilité
   - Quand utiliser : Toujours! Si une classe fait trop de choses, la diviser
   - Exemple : Séparer validation, persistance, et logique métier

2. OPEN/CLOSED PRINCIPLE (OCP)
   - Ouvert à l'extension, fermé à la modification
   - Quand utiliser : Utiliser l'héritage et les interfaces plutôt que modifier du code existant
   - Exemple : Ajouter de nouvelles formes sans modifier le calculateur d'aire

3. LISKOV SUBSTITUTION PRINCIPLE (LSP)
   - Les sous-classes doivent être substituables à leurs classes parentes
   - Quand utiliser : Vérifier que les sous-classes respectent le contrat de la classe parent
   - Exemple : Si Bird.fly() existe, Penguin ne devrait pas être un Bird

4. INTERFACE SEGREGATION PRINCIPLE (ISP)
   - Plusieurs petites interfaces > une grosse interface
   - Quand utiliser : Si des classes implémentent des interfaces mais lancent des exceptions
   - Exemple : Séparer Printable, Scannable, Faxable plutôt qu'une seule interface

5. DEPENDENCY INVERSION PRINCIPLE (DIP)
   - Dépendre d'abstractions, pas de concrétions
   - Quand utiliser : Toujours! Utiliser des interfaces pour les dépendances
   - Exemple : Injecter une interface Database au lieu de MySQL directement

===============================================================================
PATTERNS CRÉATIONNELS - Comment créer des objets
===============================================================================

1. SINGLETON
   ✓ Quand : Une seule instance nécessaire dans toute l'application
   ✓ Exemples : Configuration, Logger, DatabaseConnection, Cache
   ✗ Attention : Peut rendre le code difficile à tester

2. FACTORY
   ✓ Quand : Besoin de créer différents types d'objets selon des paramètres
   ✓ Exemples : Créer des objets Shape, Vehicle, Document selon un type
   ✗ Attention : Peut devenir complexe avec beaucoup de types

3. ABSTRACT FACTORY
   ✓ Quand : Besoin de créer des familles d'objets liés (thème, plateforme)
   ✓ Exemples : UI pour Windows/Mac, Meubles Modern/Victorian
   ✗ Attention : Ajouter un nouveau produit nécessite de modifier toutes les factories

4. BUILDER
   ✓ Quand : Objets complexes avec beaucoup de paramètres optionnels
   ✓ Exemples : Pizza, Computer, HttpRequest, SQL Query
   ✗ Attention : Verbeux pour des objets simples

5. PROTOTYPE
   ✓ Quand : Coûteux de créer des objets from scratch, mieux de cloner
   ✓ Exemples : Cloner des configurations, templates, graphiques
   ✗ Attention : Deep copy vs Shallow copy

===============================================================================
PATTERNS STRUCTURELS - Comment organiser les classes
===============================================================================

1. ADAPTER
   ✓ Quand : Besoin de faire fonctionner ensemble des interfaces incompatibles
   ✓ Exemples : Wrapper pour librairies tierces, API legacy
   ✗ Attention : Peut ajouter de la complexité

2. DECORATOR
   ✓ Quand : Besoin d'ajouter des fonctionnalités dynamiquement
   ✓ Exemples : Coffee avec additifs, Text avec formatage, InputStream Java
   ✗ Attention : Beaucoup de petites classes

3. FACADE
   ✓ Quand : Besoin de simplifier une interface complexe
   ✓ Exemples : API simple pour système complexe, librairie avec beaucoup de classes
   ✗ Attention : Peut devenir un "god object"

4. PROXY
   ✓ Quand : Contrôler l'accès à un objet (lazy loading, sécurité, logging)
   ✓ Exemples : Virtual Proxy (lazy loading), Protection Proxy (accès)
   ✗ Attention : Ajoute une indirection

5. COMPOSITE
   ✓ Quand : Structure hiérarchique arborescente (partie/tout)
   ✓ Exemples : Système de fichiers, DOM, organisation d'entreprise
   ✗ Attention : Peut être difficile de restreindre les types dans la hiérarchie

6. BRIDGE
   ✓ Quand : Séparer abstraction et implémentation pour qu'elles évoluent indépendamment
   ✓ Exemples : Remote Control / Device, Drawing API / Shapes
   ✗ Attention : Complexité accrue

7. FLYWEIGHT
   ✓ Quand : Beaucoup d'objets similaires consomment trop de mémoire
   ✓ Exemples : Caractères dans un éditeur, arbres dans un jeu, cache
   ✗ Attention : Complexité du partage d'état

===============================================================================
PATTERNS COMPORTEMENTAUX - Comment les objets communiquent
===============================================================================

1. OBSERVER
   ✓ Quand : Un objet doit notifier plusieurs autres objets d'un changement
   ✓ Exemples : Event listeners, MVC, pub/sub, notifications
   ✗ Attention : Order of notification, memory leaks

2. STRATEGY
   ✓ Quand : Plusieurs algorithmes interchangeables
   ✓ Exemples : Paiement, tri, compression, validation
   ✗ Attention : Le client doit connaître les différentes stratégies

3. COMMAND
   ✓ Quand : Encapsuler des actions comme objets (undo/redo, queuing)
   ✓ Exemples : Éditeur de texte, remote control, transactions
   ✗ Attention : Peut créer beaucoup de classes

4. TEMPLATE METHOD
   ✓ Quand : Algorithme commun avec des étapes personnalisables
   ✓ Exemples : Frameworks (JUnit), processus de données, recettes
   ✗ Attention : L'héritage peut être rigide

5. STATE
   ✓ Quand : Comportement change selon l'état interne
   ✓ Exemples : Vending machine, TCP connection, document workflow
   ✗ Attention : Beaucoup de classes d'état

6. CHAIN OF RESPONSIBILITY
   ✓ Quand : Plusieurs objets peuvent gérer une requête
   ✓ Exemples : Event bubbling, middleware, support tiers, logging
   ✗ Attention : Pas de garantie qu'une requête sera gérée

7. ITERATOR
   ✓ Quand : Parcourir une collection sans exposer sa structure
   ✓ Exemples : Collections Java, parcours de structures personnalisées
   ✗ Attention : Java a déjà Iterable/Iterator

8. MEDIATOR
   ✓ Quand : Réduire les couplages entre objets communicants
   ✓ Exemples : Chat room, air traffic control, UI components
   ✗ Attention : Le mediator peut devenir un "god object"

9. MEMENTO
   ✓ Quand : Sauvegarder/restaurer l'état d'un objet
   ✓ Exemples : Undo/redo, sauvegarde de jeu, snapshots
   ✗ Attention : Consommation mémoire

10. VISITOR
    ✓ Quand : Ajouter des opérations à des objets sans les modifier
    ✓ Exemples : Compiler AST, export en différents formats
    ✗ Attention : Difficile d'ajouter de nouvelles classes

===============================================================================
ANTI-PATTERNS À ÉVITER
===============================================================================

1. God Object
   ✗ Une classe qui fait trop de choses
   ✓ Solution : Appliquer SRP

2. Spaghetti Code
   ✗ Code sans structure claire
   ✓ Solution : Refactoring, patterns

3. Golden Hammer
   ✗ Utiliser le même pattern partout
   ✓ Solution : Choisir le bon outil pour le bon problème

4. Premature Optimization
   ✗ Optimiser avant de mesurer
   ✓ Solution : Profiler d'abord

5. Copy-Paste Programming
   ✗ Dupliquer du code
   ✓ Solution : DRY (Don't Repeat Yourself)

===============================================================================
PATTERNS LES PLUS UTILISÉS EN ENTREPRISE
===============================================================================

Top 10 (par fréquence):
1. Singleton - Configuration, Services
2. Factory - Création d'objets
3. Builder - Objets complexes
4. Adapter - Intégration de librairies
5. Decorator - Ajout de fonctionnalités
6. Observer - Events, MVC
7. Strategy - Algorithmes interchangeables
8. Template Method - Frameworks
9. Proxy - Lazy loading, sécurité
10. Facade - API simplifiée

===============================================================================
QUAND UTILISER QUEL PATTERN?
===============================================================================

CRÉATION D'OBJETS:
├─ Un seul objet global → Singleton
├─ Objet complexe avec options → Builder
├─ Créer selon un type → Factory
├─ Famille d'objets liés → Abstract Factory
└─ Copier des objets existants → Prototype

STRUCTURE:
├─ Adapter des interfaces → Adapter
├─ Ajouter des fonctionnalités → Decorator
├─ Simplifier une interface → Facade
├─ Contrôler l'accès → Proxy
├─ Hiérarchie partie/tout → Composite
├─ Séparer abstraction/implémentation → Bridge
└─ Partager des objets → Flyweight

COMPORTEMENT:
├─ Notifier des changements → Observer
├─ Algorithmes interchangeables → Strategy
├─ Encapsuler des actions → Command
├─ Algorithme commun → Template Method
├─ Comportement selon état → State
├─ Chaîne de traitement → Chain of Responsibility
├─ Parcourir une collection → Iterator
└─ Réduire les couplages → Mediator

===============================================================================
CONSEILS PRATIQUES
===============================================================================

1. Ne pas sur-ingénierie
   - N'utilisez pas un pattern juste pour utiliser un pattern
   - YAGNI (You Aren't Gonna Need It)

2. Commencer simple
   - Ajoutez des patterns quand le besoin se fait sentir
   - Refactoring progressif

3. Combinaison de patterns
   - Les patterns peuvent être combinés
   - Factory + Singleton, Strategy + Template Method, etc.

4. Tests
   - Les patterns bien utilisés facilitent les tests
   - DIP permet le mocking

5. Documentation
   - Documentez quel pattern vous utilisez et pourquoi
   - Facilite la maintenance

===============================================================================
RESSOURCES POUR APPROFONDIR
===============================================================================

Livres:
- "Design Patterns" - Gang of Four (GoF)
- "Head First Design Patterns" - Eric Freeman
- "Clean Code" - Robert C. Martin
- "Refactoring" - Martin Fowler

Sites web:
- refactoring.guru/design-patterns
- sourcemaking.com/design_patterns
- dofactory.com/net/design-patterns

Pratique:
- Refactoring Guru exercises
- Code Katas
- Open source projects
- LeetCode design questions

===============================================================================
*/

public class Designpatternsguide {
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("GUIDE DES DESIGN PATTERNS");
        System.out.println("=================================");
        System.out.println();
        System.out.println("Ce fichier contient un guide de référence rapide.");
        System.out.println("Consultez les autres fichiers pour les exercices pratiques:");
        System.out.println();
        System.out.println("1. SOLID_Exercises.java - Principes SOLID");
        System.out.println("2. CreationalPatterns.java - Patterns créationnels");
        System.out.println("3. StructuralPatterns.java - Patterns structurels");
        System.out.println("4. BehavioralPatterns.java - Patterns comportementaux");
        System.out.println();
        System.out.println("Bon apprentissage! 🚀");
    }
}
