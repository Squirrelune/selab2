Execute **ADD Step 5 — Instantiate Architectural Elements, Allocate
Responsibilities, and Define Interfaces** for Iteration 1.

Scope reminder: at this iteration the goal is the OVERALL initial system
structure, so the instantiated elements are top-level structural elements
(containers / top-level subsystems), not internal classes. Detailed
decomposition of each subsystem will happen in Iteration 2.

Tasks for this step:
1. Instantiate the top-level structural elements implied by the design
   concepts selected in Step 4 (for example: a Web UI, an API/edge layer,
   a back-end side, integration adapters, and the necessary external
   collaborators identified in Step 3).
2. For each element:
   - assign one paragraph of responsibilities;
   - state which drivers (HPS / QA / CRN / CON) the element is responsible
     for satisfying.
3. Define the interfaces between elements:
   - for each interface, name the producer, the consumer, the purpose, and
     the integration style (e.g., REST, asynchronous messaging, browser
     HTTP). Only use integration styles consistent with Step 4.
4. Do NOT yet propose internal components within these elements; that is
   Iteration 2's work.
5. Do NOT yet propose specific quality-attribute tactics (caching, retry,
   circuit breakers, autoscaling); those belong to Iteration 3.

Follow the output structure defined in the role prompt and run the self-check.
