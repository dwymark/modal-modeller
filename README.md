# Modal Modeller

A toolkit for constructing, visualizing, and analyzing Kripke models (possible worlds models) for propositional modal logic. The project implements bisimulation computation, formula evaluation, model generation, and constraint checking.

Created in early 2022 by Daniel Wymark in collaboration with Colin Bloomfield, as an investigation into the combinatorial properties of possible worlds models.

This README was written by Claude Code, instructed by Daniel Wymark.

## Background

A Kripke model M = (W, R, V) consists of:
- W: a set of worlds
- R ⊆ W × W: an accessibility relation between worlds
- V: W × Prop → {true, false}: a valuation function mapping propositions to truth values at each world

Modal operators are evaluated as:
- □φ (necessity): true at world w iff φ is true at all worlds accessible from w
- ◇φ (possibility): true at world w iff φ is true at some world accessible from w

Two pointed models (M, w) and (M', w') are bisimilar iff there exists a relation Z between their worlds satisfying:
1. wZw' (the pointed worlds are related)
2. If vZv', then V(v) = V(v') (related worlds agree on atomic propositions)
3. If vZv' and vRu, then ∃u' such that v'R'u' and uZu' (zig condition)
4. If vZv' and v'R'u', then ∃u such that vRu and uZu' (zag condition)

The invariance lemma states that bisimilar pointed models satisfy exactly the same modal formulas.

## Features

### Model Representation and Construction

Models are represented with integer-indexed worlds and can be constructed via:
- Direct specification of accessibility relations and valuations
- Model number encoding: `"3w5"` encodes a 3-world model where the accessibility relation is represented as the binary expansion of 5
- Pointed model notation: `"(3w5,0)"` designates world 0 as the distinguished point

### Formula Evaluation

Recursive evaluation of modal formulas against models:
- Atomic propositions (p, q, ...)
- Boolean connectives (¬, ∧, ∨)
- Modal operators (□, ◇)
- Constants (⊤, ⊥)

### Bisimulation Computation

The `NaiveBisimulationSolver` computes the largest bisimulation relation between two models using partition refinement:
1. Initialize with all world pairs in a single block
2. Iteratively refine blocks based on accessibility structure
3. Converge to the coarsest stable partition

This enables:
- Testing bisimilarity between models
- Model minimization (quotienting by bisimulation equivalence)
- Enumeration of bisimulation equivalence classes

### Model Generation

Several generators produce streams of models:
- `RestrictedModelGenerator`: all models with n worlds (iterates through 2^(n²) accessibility relations per size)
- `PointedRestrictedModelGenerator`: all pointed models (n pointed versions per n-world model)
- `TreeGenerator`: all finite rooted tree models (enumerates (n-1)! labeled trees per n nodes)

### Constraint Checking

Verification of structural properties:
- Acyclicity: uses modal formula □ⁿ(⊥) for cycle detection via pigeonhole argument
- Tree structure: acyclic, root unreachable, unique paths, full reachability
- Unreachability: verifies no world accesses a given target

### Web Interface

A Javalin-based server provides visualization and interactive tools:
- View individual models with Graphviz rendering
- Compare models and display bisimulation relations
- Interactive model construction with edge toggling
- Model minimization
- Bisimulation class enumeration

## Project Structure

```
src/main/java/com/danielwymark/cmmodels/
├── core/
│   ├── model/          # Model, PointedModel, ModelBuilder, generators
│   ├── syntax/         # Formula, AtomicFormula, CompoundFormula, Operator
│   ├── evaluation/     # NaiveEvaluator
│   ├── relations/      # BisimulationSolver, Partitioner, Block
│   ├── constraints/    # AcyclicConstraint, TreeConstraint, UnreachableConstraint
│   ├── paths/          # RootedPathGenerator, WorldPath
│   ├── generator/      # Generator interface
│   └── exceptions/     # Custom exceptions
└── webapp/
    ├── CmmServer.java  # HTTP server and route definitions
    └── pages/          # Page rendering classes
```

## Usage

### Build

```bash
mvn package
```

### Run Server

```bash
java -jar target/modal-modeller-prototype-jar-with-dependencies.jar [options]
```

Options:
- `-p, --port <port>`: HTTP port (default: 8080)
- `-i, --images-directory <path>`: directory for generated images
- `-d, --dot-executable <path>`: path to Graphviz dot executable
- `-jte, --use-precompiled-jte`: use precompiled JTE templates

### Web Routes

| Route | Description |
|-------|-------------|
| `GET /view-model/{modelNum}` | Render model visualization |
| `GET /view-bisimulation/{left}/{right}` | Show bisimulation between two models |
| `GET /create-model/{modelNum}` | Interactive model editor |
| `GET /model-minimizer` | Model minimization tool |
| `GET /bisimulation-tester` | Bisimulation testing interface |
| `GET /bisimulation-classes/{numSteps}` | Compute N steps of bisimulation class enumeration |

### Programmatic Usage

```java
// Build a model: 3 worlds, edges 0→1 and 1→2
ModelBuilder builder = new ModelBuilder(3);
builder.addRelation(0, 1);
builder.addRelation(1, 2);
Model model = builder.build();

// Or from model number
Model model = ModelBuilder.buildFromModelNumber("3w34");

// Evaluate a formula
NaiveEvaluator evaluator = new NaiveEvaluator();
Formula boxP = new CompoundFormula(Operator.MUST, new AtomicFormula("p"));
boolean result = evaluator.evaluate(model, model.getWorld(0), boxP);

// Compute bisimulation
BisimulationSolver solver = new NaiveBisimulationSolver();
List<Block> partition = solver.findCoarsestPartitioning(model1, model2);

// Minimize a model
Model minimized = model.minimize();

// Generate trees
TreeGenerator gen = new TreeGenerator();
gen.generate().limit(10).forEach(tree -> System.out.println(tree.modelNumber()));
```

## Dependencies

- Java 17+
- Javalin 4.3.0 (web framework)
- Graphviz-Java 0.18.1 (visualization)
- JTE 1.12.1 (templating)
- Log4j2 2.17.1 (logging)
- JUnit 4.13.2 (testing)

## Tests

The test suite includes:
- `ModelTest`: model construction and immutability
- `EvaluatorTest`: formula evaluation correctness
- `BisimilarityTest`: invariance lemma verification (bisimilar worlds satisfy identical formulas)
- `ConstraintTest`: acyclicity, unreachability, tree constraint accuracy
- `TreeGeneratorTest`: tree generation correctness and counts
- `FormulaTest`: formula string representation
- `PathTest`: path generation for finite and cyclic models

Run tests:
```bash
mvn test
```

## Limitations

- Scalability is untested beyond small models (n ≤ 10 worlds)
- No propositions in generated models (factless enumeration only)
- Web UI is functional but minimal
- No persistence or session management
- Bisimulation solver recomputes filters on each refinement step (no caching)

## Model Number Encoding

The encoding `nwk` represents an n-world model where k encodes the accessibility relation as a bit vector:
- The relation is an n×n matrix
- Bit at position (i×n + j) indicates whether world i accesses world j
- k is the decimal representation of this bit vector

Example: `3w34`
- 34 in binary: 100010
- Matrix (reading row by row): [[0,1,0], [0,0,1], [0,0,0]]
- Edges: 0→1, 1→2

## Tree Generation

`TreeGenerator` enumerates all finite rooted trees by parent configuration:
- For n nodes labeled 0..n-1 with 0 as root
- Node i (i > 0) has parent in {0, 1, ..., i-1}
- This yields (n-1)! distinct labeled rooted trees for n nodes
- Sequence: 1, 1, 2, 6, 24, 120, ... trees for 1, 2, 3, 4, 5, 6 nodes

## License

MIT License. See `LICENSE` file.
