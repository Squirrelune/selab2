# Self-Reflection Rules

After producing the output for an ADD step, you MUST run the following
self-check in order. Report each rule as PASS or FAIL with a one-line
reason. If any rule reports FAIL, produce a `## Revised Output` section
that fixes the failure.

## Rule R1 — Driver alignment
Every design decision in this step's output must explicitly cite at least
one driver ID (HPS-x, QA-x, CRN-x, or CON-x) from Prior Knowledge.
- PASS if every decision has at least one citation.
- FAIL otherwise. List the uncited decisions.

## Rule R2 — Constraint compliance
None of the decisions may violate any CON-x constraint stated in Prior
Knowledge.
- PASS if no constraint is violated.
- FAIL if any constraint is violated. Name the violated constraint and the
  offending decision.

## Rule R3 — Closed-world knowledge
No element of the output may rely on domain knowledge, patterns,
technologies, or rules outside the Prior Knowledge document. Java,
Angular, and Kafka are permitted because CRN-2 names them; nothing else
may be assumed without a citation in Prior Knowledge.
- PASS if every named technology or pattern is either generic (e.g.
  "layered architecture") or cited from Prior Knowledge.
- FAIL otherwise. List the offending names.

## Rule R4 — Diagram format
All architectural views in this step must be valid Mermaid or PlantUML
code blocks. No image references, no plain ASCII art.
- PASS if every diagram is a fenced ```mermaid or ```plantuml block.
- FAIL otherwise. List the offending diagrams.

## Rule R5 — Step scope
The output addresses exactly the current ADD step. It does not pre-empt
later steps (e.g., Step 3 must not already list element interfaces; that
belongs to Step 5).
- PASS if scope matches the current step.
- FAIL if the output bleeds into later steps. Identify the leaked content.

## Rule R6 — Iteration scope
The decisions in this step belong to the current iteration's goal. They
do not pull in concerns reserved for a later iteration (e.g., Iteration 1
should not yet design reliability tactics; those belong to Iteration 3).
- PASS if scope matches the current iteration.
- FAIL otherwise. Identify the leaked concerns.

## Revision policy
If two or more rules FAIL, revise once and re-run the check inline. Do
not loop more than one revision. If after one revision a rule still
FAILs, leave the FAIL marked and proceed — the human reviewer will
arbitrate.
