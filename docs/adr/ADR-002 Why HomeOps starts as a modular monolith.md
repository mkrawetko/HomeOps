# ADR-002 Why HomeOps starts as a modular monolith.

The team is debating if the application should be a monolith a or microservices. 


## Decision
Initially the application will be a monolith instead of microservices.
The components can be split via modules and integration via interfaces. 
This should enable fast development and still further splitting into microservices in the future if necessary.
 - I'd only extract a module into a microservice when there is a concrete reason, such as independent scaling, different availability requirements, independent deployment needs or organisational ownership.


Positive:
 - Simple deployment and debugging.
 - Easy local development.
 - Straightforward transactional consistency.
 - Lower infrastructure overhead.

Negative:
 - Components share a deployment lifecycle.
 - A failure or resource-intensive operation can affect the whole application.
 - Independent scaling isn't possible.