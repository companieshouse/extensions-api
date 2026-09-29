# Overview

As a user progresses the web journey implemented at [`extensions-web`](https://github.com/companieshouse/extensions-web) calls will come in to this API.  The Api will interpret & validate calls made to it and, when satisfied, will build up an extension request object in Mongo.  When the user presses the final 'Confirm and Submit' button at the end of the web journey the frontend will make a request to `extensions-processor-api` which will read the mongo data this service built and from that forward the extensions request on to chips.

[Return to contents](/docs/README.md)
