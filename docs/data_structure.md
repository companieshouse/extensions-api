# Data Structure

- Companies can have multiple extension **Requests** (see [`requests`](/src/main/java/uk/gov/companieshouse/extensions/api/requests/RequestsController.java))
- Each request can have multiple **Reasons** (see [`requests`](/src/main/java/uk/gov/companieshouse/extensions/api/reasons/ReasonsController.java))
- Each reason can have multiple **Attachments** (see [`attachments`](/src/main/java/uk/gov/companieshouse/extensions/api/attachments))

## MongoDB

The built-up data is stored inside the `extension_requests` collection of the `extension_requests` database in mongo.  Each request gets its own document. Requests for a specific company can be searched for with
`{ companyNumber: RegExp('12345678') }`.  While this api is still building the request it should be in state `OPEN`.  Once submitted it becomes state `SUBMITTED` from which it will be accepted or rejected downstream.
