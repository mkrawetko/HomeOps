# ADR-001 Why Home assistant is source of truth for smart home devices

We are building an application for operational support of smart devices at home.
It will provide visibility for smart home components.

The team is debating what should this application use as a source of truth. The options are HA or directly checking with devices.

## Decision
Home Assistant will be the canonical integration layer and source of reported device state for HomeOps.

HomeOps will not communicate directly with individual smart devices. It will consume the normalised state provided by Home Assistant through its API.

HomeOps will retain the timestamp and availability information associated with observations to distinguish current state from potentially stale information.


## Alternative Options

### Using each device separately

Pros:
 - device itself is a source of truth
Cons:
 - Complex integration. Devices integrate via different protocols like Matter over Thread, Matter over Wifi, WIFI which makes it very expensive to support all these.  


### Using HA as a source

Pros:
 - HA already integrates with all the smart devices. It knows their statuses. It provides an http api to query information from it.

Cons:
 - It is not really the source of truth but it is very practical approach still. 


### Implementing a separate integration platform

You could build your own abstraction for Matter, Thread, Wi-Fi and other protocols.

The main disadvantages are duplicated functionality, ongoing maintenance and significantly higher implementation complexity.

This is worth documenting.