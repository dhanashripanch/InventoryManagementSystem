Username and Passwords for all the users are:

Username: Dhanashri, Password: dhanashri

Username: Abhishek, Password: abhishek

Username: Antho, Password: antho

Username: Vishu, Password: vishu

Username: Piyu, Password: piyu

Username: Jeremy, Password: jeremy

Based on the code, these are the users assigned to each group or role:

INV_GROUP: Dhanashri, Antho
OWNER_GROUP: Dhanashri, Abhishek, Vishu, Piyu
ADMIN_GROUP: Dhanashri, Abhishek, Jeremy

Let's analyze the code and identify the users based on each group or role in detail:

Dhanashri: Belongs to INV_GROUP, OWNER_GROUP, and ADMIN_GROUP.
Abhishek: Belongs to OWNER_GROUP and ADMIN_GROUP.
Antho: Belongs to INV_GROUP.
Vishu: Belongs to OWNER_GROUP.
Piyu: Belongs to OWNER_GROUP.
Jeremy: Belongs to ADMIN_GROUP.



Let's discuss first three examples for the users - Dhanashri, Abhishek and Antho


Dhanashri:

![DhanashriLogin](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/9bc92631-f965-4692-b409-42edb31d3329)

![DhanashriLoginSuccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/577f1b79-2175-4402-92f2-33c14266979c)


Dhanashri belongs to INV_GROUP, OWNER_GROUP, and ADMIN_GROUP.

She has access to the following areas:
Admin App Content: Since she belongs to the ADMIN_GROUP, she can access content under /admin/* and /welcome.xhtml because the ADMIN_ROLE is allowed.

![DhanashriAdminAccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/1d04fe3a-c8f7-4925-a0e5-0aedd6111c63)

Owner App Content: Since she belongs to the OWNER_GROUP, she can access content under /owner/* and /welcome.xhtml because the OWNER_ROLE is allowed.

![DhanashriOwnerAccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/b199c68f-d999-4916-a040-ac5161474213)

Inventory user App Content: Since she belongs to the INV_GROUP, she can access content under /inv/* and /welcome.xhtml because the INV_ROLE is allowed.

![DhanashriInventoryAccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/4f1695f0-1fa1-4b73-a76b-92db01bfd88d)


Abhishek:

![AbhishekLogin](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/b0823cc4-b23c-4cd3-90d8-952bf7c90f0f)

![AbhishekLoginSuccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/441b1411-a4d2-4af2-b9fe-0859f7bf47d6)

Abhishek belongs to OWNER_GROUP and ADMIN_GROUP.

He has access to the following areas:
Admin App Content: He can access content under /admin/* and /welcome.xhtml because the ADMIN_ROLE is allowed.

![AbhishekAdminAccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/25e64723-ea6c-4f8e-8b0b-0a300399e1fc)

Owner App Content: He can access content under /owner/* and /welcome.xhtml because the OWNER_ROLE is allowed.

![AbhishekOwnerAccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/410171e9-c5b0-4c0c-b4be-ea15205bd181)

He does not have access to Inventory App Content because he is not part of those INV_GROUP.

![AbhishekInventoryAccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/0e3cb708-672a-4bb4-ad97-11996577bb02)


Antho:

![AnthoLogin](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/56ebb3a5-9d33-4a43-a0cb-4e2b1fc436af)

![AnthoLoginSuccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/5f02a9e4-b421-4c78-a960-2e39edf16aa6)

Antho belongs only to the INV_GROUP.

She has access only to Inventory user App Content:
Inventory user App Content: She can access content under /inv/* and /welcome.xhtml because the INV_ROLE is allowed.

![AnthoInventoryAccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/24b4caf9-bc16-4657-8987-f17db2c62dca)

She does not have access to Admin App Content or Owner App Content because he is not part of those respective groups.

![AnthoAdminAccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/d4031fec-3e5b-42f3-a2a3-ca97728f7ee9)

![AnthoOwnerAccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/0f38790c-231c-4a50-b5f0-fa9405578de9)
