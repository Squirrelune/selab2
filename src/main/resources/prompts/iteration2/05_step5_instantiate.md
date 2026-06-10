Execute **ADD Step 5 — Instantiate Architectural Elements, Allocate
Responsibilities, and Define Interfaces** for Iteration 2.

Tasks for this step:

1. **Instantiate the back-end components** consistent with the service
   decomposition concept selected in Step 4. The set of components MUST
   collectively cover all six use cases HPS-1..HPS-6.

   For the HPS-2 Change-Prices flow, the back-end MUST expose
   responsibilities for: (a) accepting a price change request from an
   authorized user for a specific hotel and date set; (b) calculating all
   rates and room-type prices that derive from a changed base rate;
   (c) running the calculation in **simulation mode** when requested; and
   (d) **publishing** the resulting prices so they become queryable and so
   they are received by the **Channel Management System**. These four
   responsibilities can live in one component or in multiple components —
   you choose, but the choice must be justified against the use case
   description and the decomposition strategy from Step 4.

2. For **each component**, provide:
   - one paragraph of responsibilities;
   - the use cases it realises (HPS-x);
   - the other drivers it is responsible for (cite QA-x, CRN-x, CON-x).

3. **Define the interfaces** in two groups:

   3a. **External interfaces** of the system:
   - the public REST query API for HPS-3 (consumer: external systems);
   - the user-facing REST endpoints for HPS-1, HPS-2, HPS-4, HPS-5, HPS-6
     (consumer: the Web UI);
   - the outgoing interface to the Channel Management System for the
     publication step of HPS-2 (consumer: external CMS);
   - the authentication interface against the cloud provider identity
     service (CON-2).
   For each, give: producer / consumer / purpose / integration style /
   the use case or driver it serves.

   3b. **Internal interfaces** between back-end components:
   - synchronous calls (give a short purpose label, e.g.,
     `PricingService -> RateService.recalculateDerivedPrices`);
   - asynchronous events / messages (give a topic name at a conceptual
     level, e.g., `prices.published`, and the conceptual payload —
     do not invent JSON schemas).
   Cite which driver each interface serves.

4. Do NOT yet introduce reliability tactics (retry / outbox / circuit
   breaker / idempotency keys / cache layers / autoscaling rules) — those
   belong to Iteration 3. If a driver of this iteration is hard to fully
   satisfy without such tactics, mark it as **Partially satisfied** here
   and note that Iteration 3 will close the gap.

Follow the output structure defined in the role prompt and run the self-check.
