Execute **ADD Step 3 — Choose One or More Elements of the System to Refine**
for Iteration 3.

In Iteration 2 you instantiated back-end components and interfaces. In
Iteration 3 you refine the **subset** of those elements that carry the
runtime risk for the in-scope quality drivers.

Tasks for this step:

1. Restate (one or two sentences) the Iteration 2 back-end components and
   the external collaborators (Web UI, identity service, CMS) that bear on
   the runtime path.

2. From those elements, **select the ones to refine in Iteration 3** by
   adding tactics. The selection MUST justify, per element, which
   quality-driver risks it bears. The typical risk mapping you should
   expect to find:
   - the HPS-2 publication path bears QA-1 (latency target) and QA-2
     (100 % delivery to CMS and queryable path);
   - the HPS-3 query path bears QA-3 (99.9 % availability) and QA-4
     (100 K → 1 M queries/day, ≤ 20 % degradation);
   - the integration boundary to the Channel Management System bears QA-2
     and partly QA-1;
   - the whole back-end bears QA-8 (monitorability of publish-time
     measures).

3. For each chosen element, state which **specific QA scenario** it must
   help satisfy. Quote the QA wording from Prior Knowledge (e.g., "< 100 ms",
   "99.9 %", "100 %", "1 M queries/day").

4. Do NOT yet propose tactics or new components — that is Step 4
   (concepts) and Step 5 (instantiation).

Follow the output structure defined in the role prompt and run the self-check.
