Welcome to the sock storage.

This project allows you to store your socks in the h2 database. It supports all CRUD operations needed to add new socks, 
get available, delete them and change their properties. 

To get socks data user baseurl/socks route.
To add, update, delete socks use /baseurl/<operation> route, where <operation> is what you want to do (delete, create
update).

The entities used in the project describe database tables and there are only two DTOs. I used create dto for both POST
and UPDATE requests because they needed same data. However, in larger projects it is not recommended to do like this.

In the project I used H2 database which information of can be found under this link:
https://h2database.com/html/main.html
