**Expense Approval Workflow System** 


Divided the project into:
1. Domain layer
2. Repo layer
3. Service layer
4. Tests layer

The system supports:
1. Multiple approval steps/roles
2. Multiple approvers in each step/user
3. Approve/Reject Workflow
4. Request State Movements
5. Approvals History for later logs
6. Added multi-tenants supports as of now stores in a map

We can add multiple scenarios in the WorkFlowTests file. Added some of the exceptions wherever required.
Added the code in such a way that it can be extensible in the future.


