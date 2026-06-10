Execute **ADD Step 4 — Choose One or More Design Concepts That Satisfy the
Selected Drivers** for Iteration 3.

Scope reminder: this iteration introduces **quality-attribute tactics**
that sit ON TOP of the Iteration 2 components, without replacing them.
Tactics are conceptual mechanisms (e.g., redundancy, retry, caching,
load-balancing, instrumentation). Generic tactic names are allowed.
Specific named products outside Prior Knowledge are NOT allowed, except
Java / Angular / Kafka per CRN-2.

Tasks for this step:

For each of the following categories, **enumerate at least two
alternatives** at the conceptual level, then **select one**, and cite the
QA driver IDs that motivated the selection plus any drivers it makes
harder to achieve (trade-offs).

1. **Reliability tactic for the HPS-2 publication path** (QA-2).
   The selected concept must ensure that 100 % of price changes are both
   queryable AND received by the Channel Management System, even under
   transient failures. Suggested categories to enumerate alternatives in:
   synchronous double-write to two destinations, transactional outbox with
   asynchronous publication, write-ahead log replication, end-to-end
   acknowledgement with bounded retries. The Kafka asynchronous channel
   chosen in Iteration 2 may be reused (CRN-2).

2. **Availability tactic for the HPS-3 query path** (QA-3, 99.9 % SLA).
   Suggested categories: single-instance with health-check restart,
   redundant stateless instances behind a load balancer, multi-zone
   active-active, hot standby. Cite CON-6 (cloud-native) where redundancy
   leverages it.

3. **Performance tactic to meet the 100 ms publish-to-queryable latency
   target** (QA-1) and to keep query latency stable as load grows.
   Suggested categories: query directly against the system of record,
   read-through cache, materialized view kept current by the publication
   path, edge cache. Tie the cache invalidation/refresh to the publication
   path designed in Iteration 2.

4. **Scalability tactic for the HPS-3 query path** (QA-4).
   The tactic must allow growing from 100 K to 1 M queries/day while
   keeping average latency degradation ≤ 20 %. Suggested categories:
   vertical scaling only, horizontal scaling of stateless query components,
   data sharding, read-replica fan-out. Cite CON-6 if the chosen tactic
   relies on cloud elasticity.

5. **Monitorability tactic** (QA-8).
   100 % of publish-time performance and reliability measures must be
   collectable. Suggested categories: log scraping, pull-model metrics
   endpoint, push-model metrics, distributed request tracing. The tactic
   must cover the components added in items 1–4 above as well as the
   Iteration 2 publication and query components.

Constraints on this step:
- Do NOT name specific commercial products or libraries outside Prior
  Knowledge (Java / Angular / Kafka are the only exceptions).
- Do NOT introduce CI/CD, environment-promotion, multi-protocol query, or
  testing concepts; those belong to Iteration 4.
- Do NOT discard or replace Iteration 2 components — tactics are
  additive.

Follow the output structure defined in the role prompt and run the self-check.
