# Manual Testing

In order to complete the main extensions-web journey or to simulate it with direct calls to this api a company in a specific state must exist in mongo.  Due to this state being time-sensitive it is likely no suitable company will exist, and thus you will need to set one up yourself.

## Making a Company able to complete the journey
1. Open MongoDB & connect to the environment you wish to test (e.g. CIDEV)
2. Go to the `company_profile` database and open the `company_profile` collection within
3. Open the document for the company number you want to file an extension for 
    1. It may help to search for it e.g. `{ _id:RegExp("00000017") }`
4. Overwrite `$.data.accounts.overdue` with `false`
5. Overwrite `$.data.accounts.next_due` with any date in the future but within 30 (?) days
6. Overwrite `$.data.accounts.next_accounts.due_on` with any date in the future but within 30 (?) days
7. Overwrite `$.data.accounts.next_accounts.period_end_on` with any date in the future but within 30 (?) days
