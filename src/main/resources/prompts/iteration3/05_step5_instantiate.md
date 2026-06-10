Execute **ADD Step 5 — Instantiate Architectural Elements, Allocate
Responsibilities, and Define Interfaces** for Iteration 3.

Tasks for this step:

1. **Instantiate new elements** introduced by the tactics selected in
   Step 4. Typical candidates (you decide based on Step 4 selections):
   - a reliable-publication mechanism (e.g., an outbox table or message
     buffer + a publisher process);
   - replicated stateless instances of the HPS-3 query component;
   - a cache / materialized read-side for HPS-3;
   - a load balancer (logical element) in front of replicated instances;
   - a monitoring backbone (metrics endpoints, scraper / collector,
     dashboard).
   Only instantiate elements that are direct consequences of Step 4
   selections.

2. **Augment Iteration 2 components** with new responsibilities only —
   do NOT redesign or rename them. For each augmented component:
   - state the new responsibility added in this iteration;
   - state which QA driver(s) that responsibility serves;
   - state which Iteration 2 responsibility is unchanged.
   Typical augmentations: writing to the outbox before commit;
   emitting metrics; exposing a health endpoint; honouring idempotency
   keys; refreshing or invalidating the read-side.

3. **Define the new interfaces** introduced by Iteration 3:
   - producer / consumer / purpose / integration style / served QA
     driver IDs;
   - include: outbox-publisher → Kafka topic, publisher → CMS retry
     channel, query component → cache, all components → metrics
     endpoint, load balancer → instances.

4. **Quantify** wherever possible (cite the QA scenario numbers):
   - HPS-2 publication-to-queryable target: < 100 ms (QA-1);
   - query SLA: 99.9 % (QA-3);
   - query growth: 100 K → 1 M / day with ≤ 20 % latency degradation
     (QA-4);
   - 100 % of publish-time measures collectable (QA-8);
   - 100 % publication-to-CMS success (QA-2).

5. Do NOT introduce CI/CD pipelines, environment promotion, testing
   infrastructure, or multi-protocol query endpoints — those belong to
   Iteration 4.

Follow the output structure defined in the role prompt and run the self-check.
