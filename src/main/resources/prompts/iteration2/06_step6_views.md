Execute **ADD Step 6 — Sketch Views and Record Design Decisions** for
Iteration 2.

Produce THREE views, each as a **Mermaid or PlantUML** code block (use
fenced ```mermaid or ```plantuml). Image references, screenshots, and
ASCII drawings are not acceptable.

---

**View 1 — Back-end Component View**

- Show the back-end components from Step 5 inside the Hotel Pricing System
  boundary, plus their connections to: the Web UI, the API edge (if you
  modelled one in Iteration 1), the cloud-provider identity service
  (CON-2), and the Channel Management System.
- Every connection MUST be labelled with the integration style chosen in
  Step 4 / Step 5 (e.g., REST, asynchronous message via Kafka topic,
  browser HTTP).

---

**View 2 — Sequence Diagram for HPS-2 Change Prices (happy path)**

The sequence MUST cover, in order:

1. The authorized user submits a base-rate price change via the Web UI.
2. The request traverses the API edge (and authorization check, citing
   QA-5).
3. The back-end component(s) calculate all derived rates and room-type
   prices (cite HPS-2 wording).
4. Optionally: simulate-before-commit branch (still HPS-2 wording).
5. On commit: persistence of the changed prices.
6. Publication so that the new prices become queryable AND are received
   by the Channel Management System (cite HPS-2 wording).

Do NOT include retry, dead-letter, or outbox steps in this happy-path
diagram — reliability tactics belong to Iteration 3.

---

**View 3 — Sequence Diagram for HPS-3 Query Prices (happy path)**

Show BOTH alternative entry points consistent with the use case
description:

- a user querying via the Web UI;
- an external system querying via the public REST query API.

Stop the sequence at the back-end query component returning the price.

---

**Design Decisions Log**

After the three views, produce a table with columns:

| Decision ID | Decision | Drivers Addressed | Alternatives Considered | Rationale | Trade-offs |

- Decision IDs use the form **D2.<n>** (2 for iteration 2).
- One row per significant decision made in Step 4 or Step 5 of this
  iteration. Carry the alternatives and trade-offs you already enumerated
  in those steps.

Follow the output structure defined in the role prompt and run the self-check.
