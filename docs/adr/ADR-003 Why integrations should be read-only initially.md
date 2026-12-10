ADR-003 Why integration should be read-only initially

# Decision
The integration will be read-only initially.
Dedicated service identities with the minimum permissions required for monitoring will be created for Home Assistant and MikroTik.
HomeOps will initially support read-only operations. It will not be able to modify router configuration, firewall rules, VPN configuration or smart-device states.

The HomeOps app will not be able to modify any router configuration like Firewall, VPN etc. It should also not be able to manage smart devices in Home Assistent. 

