# Documentation Style Guide

This guide establishes standards for neutral, academic documentation tone suitable for technical and research projects.

## Core Principles

1. **Neutrality**: State facts without promotional language, hype, or emotional appeals
2. **Precision**: Use exact numbers, proper mathematical notation, and technical terminology
3. **Honesty**: Acknowledge limitations, uncertainties, and the exploratory nature of work
4. **Clarity**: Organize information logically with clear section headers and concise prose

## Tone Characteristics

### What to Do

- Use precise, factual language: "1,247 verified instances" not "lots of instances"
- State current status directly: "This project implements..." not "This exciting project implements..."
- Acknowledge limitations explicitly: "This work is primarily empirical and computational"
- Use conditional/technical phrasing: "exists only when conditions X and Y hold..."
- Cite sources with attribution: "Smith (2015): Novel approach to problem X"
- Distinguish facts from interpretations clearly
- Maintain academic detachment when describing accomplishments

### What to Avoid

- Promotional language: "revolutionary", "groundbreaking", "exciting", "amazing"
- Superlatives without evidence: "best", "most powerful", "incredibly fast"
- Emotional appeals: "you'll love", "fascinating", "beautiful" (unless mathematically precise)
- Hype: Multiple exclamation points, excessive enthusiasm
- Vague claims: "many", "significant improvements" (use numbers instead)
- Over-confidence: State uncertainty where it exists

### Example Comparisons

**Good** (neutral, precise):
> Performance benchmarks (N=1000 trials):
> - Mean execution time: 14.3ms (±2.1ms SD)
> - 3.2× faster than baseline implementation

**Bad** (promotional, vague):
> Amazing performance! Super fast execution:
> - Way quicker than before!
> - You won't believe how much faster this is!

**Good** (honest limitation):
> Limitations: The current implementation handles only cases where parameter k < 100. Extension to larger k requires algorithmic modifications not yet implemented.

**Bad** (defensive or apologetic):
> Unfortunately, we weren't able to support large k values yet, though we tried really hard and hope to add it someday.

## Formatting Standards

### Minimal Bold Formatting

- **Avoid bold for emphasis** - Use sparingly and only when essential
- Use headers (##, ###) to create structure instead of bold text
- Use code formatting (\`) for technical terms, not bold
- Reserve bold only for critical warnings or absolutely essential emphasis (rare)

### Preferred Formatting Elements

1. **Headers**: Create hierarchy with ##, ###, ####
2. **Lists**: Use bullets (-) or numbers (1., 2., 3.) for organization
3. **Code blocks**: For commands, code snippets, file paths
4. **Inline code**: For technical terms, variable names, file names
5. **Links**: Standard markdown [text](url) format
6. **Mathematical notation**: Unicode symbols (ℤ, ⊕, ≤) or LaTeX in appropriate contexts

### Avoid

- ~~Excessive~~ **bold** or *italic* _emphasis_
- Emojis (unless explicitly requested)
- Exclamation points (except in section titles like "What is X?" if natural)
- ALL CAPS for emphasis
- Decorative horizontal rules (---) between every section
- Block quotes for regular content (reserve for actual quotations)

## Language Style

### Verb Tense

- **Present tense** for current state: "This implementation provides..."
- **Past tense** for completed work: "Johnson (2018) demonstrated..."
- **Future tense** sparingly, only for concrete plans: "Extension to distributed systems is planned for version 2.0"

### Voice

- **Active voice** preferred: "The algorithm processes 10⁶ items per second"
- **Passive voice** acceptable when appropriate: "Results were validated against reference implementation"
- Avoid first person ("we", "our") except when distinguishing contributions or in specific contexts

### Sentence Structure

- **Concise** - Remove unnecessary words
- **Parallel structure** in lists
- **Technical precision** - Use proper terminology consistently
- **Avoid run-ons** - Break complex thoughts into multiple sentences

## Mathematical Content

### Notation Standards

- Use Unicode mathematical symbols when available: ℤ, ⊕, ×, ≤, ≥, ∈, ⊆, ∀, ∃
- Use subscripts/superscripts where supported: x₁, x₂, aⁿ, bᵐ
- Define all notation on first use
- Be consistent with variable names throughout documentation

### Mathematical Statements

- State definitions precisely: "A graph G is connected if for every pair of vertices u, v ∈ V..."
- Include conditions explicitly: "where n, m are coprime integers and n > 1"
- Distinguish informal explanations from formal definitions
- Provide both mathematical and intuitive descriptions when helpful

## Section Organization

### Typical Documentation Structure

1. **Title** - Project or document name
2. **Brief overview** - One paragraph summary
3. **Detailed explanation** - Multi-paragraph background if needed
4. **Quick start** - Practical getting-started information
5. **Core content** - Main documentation organized by topic
6. **Status/context** - Current state and limitations
7. **References** - Citations and attribution

### Section Headers

- Use descriptive, neutral titles: "Performance Metrics" not "Amazing Performance!"
- Maintain consistent header levels (## for major sections, ### for subsections)
- Keep headers concise (2-5 words typically)
- Use nouns or noun phrases: "Implementation Status", "Core Features"

## Numbers and Statistics

### Precision Standards

- Provide exact counts when known: "1,247 test cases", "98 benchmark configurations"
- Include confidence intervals or error bounds: "95% CI: [12.1ms, 14.7ms]"
- State sample sizes: "N=1000 trials", "tested across 15 datasets"
- Use scientific notation appropriately: "~10⁵ operations/second", "O(n log n) complexity"
- Round consistently based on precision: "μ=14.3ms" (not "μ=14.284736ms")

### Comparisons

- Use multiplication factors: "3.2× faster" not "320% faster"
- Include absolute numbers: "50% reduction in memory usage (from 2.4GB to 1.2GB)"
- Provide denominator: "achieved 87/100 test cases" not just "most test cases"

## Attribution and Citations

### In-Text Citations

- Author (Year): "Smith (2015): Novel optimization techniques"
- Multiple authors: "Johnson et al. (2020): Distributed algorithms for problem X"
- Include paper titles or descriptions in references section

### Project Status

- State explicitly the nature of the project: "This is an experimental implementation"
- Distinguish original contributions from implementation of known methods
- Credit sources for algorithms, methods, and theory
- Be clear about scope: "primarily focused on empirical validation"

## Code and Technical Content

### Command Examples

- Use code blocks with language specification when available:
  ```bash
  python script.py --input data.csv
  ```
- Show complete commands with all necessary flags
- Include comments for complex examples
- Show expected output when relevant

### File Paths

- Use inline code formatting: `src/core/algorithm.py`
- Use forward slashes consistently: `data/results/output.json`
- Include file extensions: `.md`, `.py`, `.json`, `.cpp`

### Technical Terms

- Define specialized terms on first use
- Use inline code for variable names, function names, file names
- Maintain consistent terminology (avoid alternating between synonyms)
- Link to detailed documentation when appropriate

## Honesty and Limitations

### Acknowledge Uncertainty

- "These results are preliminary and require further validation"
- "This approach is primarily empirical; theoretical analysis is ongoing"
- Use qualifiers when appropriate: "approximately", "estimated", "observed in practice"

### State Limitations Clearly

- Computational constraints: "tested for N ≤ 1000 due to memory limitations"
- Scope boundaries: "covers standard use cases but not edge cases X and Y"
- Known issues: "current implementation has O(n²) complexity; optimization planned"

### Avoid

- Defensive language: "we tried our best", "it's not perfect but..."
- Over-apologizing for limitations
- Hiding or downplaying problems
- Making excuses

## Final Checklist

Before finalizing documentation, verify:

- [ ] Zero or minimal bold formatting (reserve for critical warnings only)
- [ ] No promotional language or hype
- [ ] Precise numbers and statistics provided
- [ ] Mathematical notation is correct and consistent
- [ ] Limitations stated clearly
- [ ] Sources cited appropriately
- [ ] Headers create clear structure
- [ ] Code examples are complete and correct
- [ ] Technical terms defined on first use
- [ ] Tone remains neutral throughout

## Summary

The goal is **academic neutrality with technical precision**. Write as if documenting results for a technical audience that values clarity, honesty, and rigor over marketing and enthusiasm. Let the work speak for itself through precise facts and clear explanations.
