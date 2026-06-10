Execute **ADD Step 6 — Sketch Views and Record Design Decisions** for
Iteration 3.

Produce THREE views, each as a **Mermaid or PlantUML** code block (use
fenced ```mermaid or ```plantuml). Image references, screenshots, and
ASCII drawings are not acceptable.

---

**View 1 — Deployment / Availability View**

Show, at the conceptual level, how the components from Iteration 2 plus
the new elements from Iteration 3 are deployed for availability and
scalability. The diagram MUST show:

- replicated instances of the HPS-3 query component (or whichever
  components host the query path), behind the load balancer chosen in
  Step 4;
- the reliable-publication mechanism (e.g., outbox + publisher) on the
  HPS-2 write path;
- the read-side cache or materialized view, if Step 4 selected one;
- the monitoring backbone (metrics endpoints on each instance and a
  collector / dashboard);
- the boundary to the Channel Management System and to the cloud
  identity service (already present from Iteration 2).

Label every connection with its integration style. Indicate replication
explicitly (e.g., `xN` annotation, or multiple visible boxes).

Do NOT name specific commercial products. Use generic conceptual labels
(e.g., "Load Balancer", "Cache", "Metrics Collector"). Kafka may be
named because CRN-2 names it.

---

**View 2 — HPS-2 Reliable Publication Sequence (failure-and-retry path)**

A sequence diagram for the HPS-2 publication step under a **transient
failure** scenario. The sequence MUST show:

1. The price change is committed locally (e.g., outbox row written in
   the same transaction as the price change).
2. The publisher attempts delivery to the Channel Management System.
3. A transient failure response is received.
4. The retry mechanism activates (cite QA-2 by ID inline).
5. A subsequent attempt succeeds; both the queryable read-side and the
   CMS reflect the new price.
6. The end-to-end latency budget (cite QA-1 by ID) is respected on the
   queryable side because that side does not depend on the CMS retry
   completing.

The diagram must make clear how the design guarantees 100 % publication
(QA-2) while still meeting the < 100 ms target for the queryable side
(QA-1).

---

**View 3 — HPS-3 Query Path Availability / Scalability Sequence**

A sequence diagram for the HPS-3 query path showing:

- the request hitting the load balancer;
- the load balancer routing to one of the replicated stateless instances
  (cite QA-3, QA-4 inline);
- the instance consulting the cache or materialized read-side first
  (cite QA-1, QA-4);
- a cache miss falling back to the system of record;
- a metrics emission (cite QA-8) for the request.

Indicate explicitly that two instance failures still leave the path
operational, so 99.9 % availability (QA-3) is plausible.

---

**Design Decisions Log**

After the three views, produce a table with columns:

| Decision ID | Decision | Drivers Addressed | Alternatives Considered | Rationale | Trade-offs |

- Decision IDs use the form **D3.<n>**.
- One row per significant decision made in Step 4 or Step 5 of this
  iteration. Carry the alternatives and trade-offs you already
  enumerated in those steps.

Follow the output structure defined in the role prompt and run the self-check.
