We are now starting **Iteration 3 — Addressing Reliability and Availability
Quality Attributes**.

Execute **ADD Step 2 — Establish the Iteration Goal by Selecting Drivers**.

Reminder of where we are: Iterations 1 and 2 produced (a) the overall
structure with top-level elements, (b) the back-end decomposition that
realises all six HPS-x use cases, (c) the external and internal interfaces.
All of those artefacts are in your conversation history and MUST be
preserved as Iteration 3 adds quality-attribute tactics on top of them.

Tasks for this step:

1. State Iteration 3's goal in **one sentence**. The phrase "Reliability
   and Availability Quality Attributes" must appear, but the goal must
   acknowledge that closely-coupled runtime quality drivers
   (performance, scalability, monitorability) are addressed together
   because Iteration 2 explicitly deferred them here.

2. **Select the in-scope drivers** for this iteration. The selection MUST
   include:
   - QA-1 Performance (publish < 100 ms),
   - QA-2 Reliability (100 % publication to CMS and to query path),
   - QA-3 Availability (99.9 % query SLA outside maintenance windows),
   - QA-4 Scalability (100 K → 1 M queries/day; latency degradation ≤ 20 %),
   - QA-8 Monitorability (100 % publish-time measures collectable).
   You may include CRN-2 if a chosen tactic explicitly leverages Kafka.

3. **Defer** the remaining unsolved drivers explicitly:
   - QA-6 Modifiability (multi-protocol query),
   - QA-7 Deployability,
   - QA-9 Testability,
   - CRN-3 work allocation,
   - CRN-4 avoid technical debt,
   - CRN-5 continuous deployment infrastructure,
   - CON-3 Git platform,
   - CON-4 6-month / 2-month MVP timing
   → Iteration 4, cite the Iteration Plan in Prior Knowledge.

4. State explicitly that the in-scope drivers will be addressed by adding
   tactics ON TOP OF the Iteration 2 components, NOT by re-designing them.

Follow the output structure defined in the role prompt and run the self-check.
