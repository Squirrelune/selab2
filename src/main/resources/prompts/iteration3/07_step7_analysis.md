Execute **ADD Step 7 — Perform Analysis of Current Design and Review
Iteration Goal and Achievement of Design Purpose** for Iteration 3.

Tasks for this step:

1. **Driver-by-driver review**: produce a table with one row per driver
   selected in this iteration's Step 2 (QA-1, QA-2, QA-3, QA-4, QA-8 and
   any CRN/CON you brought in, e.g., CRN-2, CON-6). Columns:
   - Driver ID
   - Quantified target (quote from Prior Knowledge: < 100 ms, 99.9 %,
     100 K → 1 M / day, ≤ 20 % degradation, 100 %)
   - Addressed by which Iteration 3 tactic(s) and which Iteration 2
     component(s) they sit on top of
   - Status: Satisfied / Partially satisfied / Not yet addressed
   - Notes (if "Partially satisfied", state explicitly which gap remains
     and which later iteration will close it).

2. **Iteration goal review**: state whether the iteration goal
   ("Addressing Reliability and Availability Quality Attributes",
   inclusive of the closely-coupled QA-1 / QA-4 / QA-8) has been
   achieved. Justify the verdict against each of the three Step 6 views:
   - View 1 (Deployment / Availability) shows redundancy + load balancer
     + outbox publisher + cache + monitoring backbone, addressing QA-3,
     QA-4, QA-2, QA-1, QA-8.
   - View 2 (HPS-2 reliable publication, failure-and-retry) shows that
     QA-2 (100 % publication) is achieved while QA-1 (< 100 ms on
     queryable side) is preserved.
   - View 3 (HPS-3 query availability / scalability) shows that QA-3
     (99.9 %) is plausible under two-instance loss and QA-4 (100 K → 1 M
     / day with ≤ 20 % degradation) is plausible via horizontal
     scaling + cache + metrics.

3. **Closed-world / constraint check**: confirm that
   - no commercial product names appear beyond Java / Angular / Kafka;
   - the Iteration 2 component boundaries are unchanged (tactics were
     additive, not redesigns);
   - no CI/CD, environment-promotion, multi-protocol query, or testing
     concepts were introduced (those belong to Iteration 4).

4. **Open items carried forward**: list every gap, risk, or "Partially
   satisfied" item from item 1, plus the deferred drivers from this
   iteration's Step 2:
   - QA-6 Modifiability (multi-protocol query),
   - QA-7 Deployability,
   - QA-9 Testability,
   - CRN-3 work allocation,
   - CRN-4 avoid technical debt,
   - CRN-5 continuous deployment infrastructure,
   - CON-3 Git platform,
   - CON-4 6-month / 2-month MVP timing
   → all go to Iteration 4. Cite the Iteration Plan in Prior Knowledge
   as the mapping authority.

5. **Backbrief to design purpose**: in one paragraph, explain how
   Iteration 3 advances the stated Design Purpose ("make initial
   decisions to support the construction of the system from scratch")
   by making the primary functionality from Iteration 2 *runtime-fit*
   — i.e., capable of meeting the publish-time, availability,
   scalability, and observability targets the business stated.

Follow the output structure defined in the role prompt and run the self-check.
