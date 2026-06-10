Execute **ADD Step 4 — Choose One or More Design Concepts That Satisfy the
Selected Drivers** for Iteration 2.

Scope reminder: this iteration is about how the back-end side is
**structurally decomposed** to realise the use cases. Quality-attribute
tactics such as caching, retry, idempotency, autoscaling, and circuit
breakers belong to **Iteration 3** and MUST NOT be introduced here.

Tasks for this step:

For each of the following design-concept categories, **enumerate at least
two alternatives** at the conceptual level, then **select one**, and cite
the driver IDs that motivated the selection plus any drivers the selection
makes harder to achieve.

1. **Service decomposition strategy** for the back-end side.
   Suggested alternatives: service-per-business-capability,
   service-per-use-case, or a modular monolith with feature modules.
   Justification must cite HPS-1..HPS-6 and CRN-2, and must remain
   consistent with the reference architecture chosen in Iteration 1.

2. **Authentication and authorization** concept.
   The selection MUST be consistent with CON-2 (cloud provider identity
   service) and QA-5. Acceptable conceptual alternatives include
   token-based delegated authentication, session-cookie delegation, or
   gateway-enforced authentication.

3. **Intra-back-end communication style for the Change-Prices workflow**
   (HPS-2).
   Alternatives at the conceptual level: synchronous request/response,
   asynchronous event/message publication, or hybrid. The selection may
   use Kafka because it is named in CRN-2; do not name any other
   messaging technology.

4. **External integration with the Channel Management System** for the
   price publication step of HPS-2. Must be consistent with CON-5.

5. **External Query API style for HPS-3**. Must be REST per CON-5. State
   explicitly that multi-protocol support (e.g., gRPC) is deferred to
   Iteration 4 per QA-6 and the Iteration Plan.

Constraints on this step:
- Do NOT introduce technologies that are not in Prior Knowledge, except
  Java, Angular, and Kafka (CRN-2 names them).
- Do NOT propose reliability/availability/performance/scalability
  tactics; those belong to Iteration 3.
- Do NOT propose CI/CD or testing strategies; those belong to Iteration 4.

Follow the output structure defined in the role prompt and run the self-check.
