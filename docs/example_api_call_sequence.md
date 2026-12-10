# Example Api Call Sequence

```
Company entered
POST /company/10000027/extensions/requests/

Illness selected
GET  /company/10000027/extensions/requests/6ad9fb9902e54f448a553dbe/reasons

Reason updates (multiple pages)
PATCH /company/10000027/extensions/requests/6ad9fb9902e54f448a553dbe/reasons/ba02f5c6-ae18-4296-bdeb-f8fbe640f76b

Add evidence
POST /company/10000027/extensions/requests/6ad9fb9902e54f448a553dbe/reasons/ba02f5c6-ae18-4296-bdeb-f8fbe640f76b/attachments

Confirm
PATCH /company/10000027/extensions/requests/6ada02d9a47ec05ecf2e8572
```
