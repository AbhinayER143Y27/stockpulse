HOW STOCKPULSE STORES DATA

1. THE MENU
   StockRepository is an interface. It only lists what a repository must do:
   findAll, findBySymbol, save, update, delete. It has no code inside.

2. TWO KITCHENS (two classes that follow the menu)
    - FileStockRepository: keeps stocks in a list and writes every change
      to data/stocks.log. On startup it rebuilds the list from the log.
    - DatabaseStockRepository: passes every call to a database.
      @Primary tells Spring which kitchen to use. Moving it switches the storage.

3. THE WAITER
   StockService only knows the menu (StockRepository).
   It never knows which kitchen is cooking.

4. WHERE THE DATABASE CODE COMES FROM
   StockJpaRepository is an empty interface that extends JpaRepository<Stock, Integer>.
   At startup Spring sees it and writes a real class for it, then makes one object.
   That object already has findAll, save, findById, delete (the code comes
   from Spring Data, not from me).
   Spring passes that object into DatabaseStockRepository's constructor.
   Same as ArrayList, except Spring writes the "new".

5. ONE CALL FROM START TO FINISH
   GET /stocks
   -> StockController.getAll()
   -> StockService.getAllStocks()
   -> StockRepository.findAll()            (the menu line)
   -> DatabaseStockRepository.findAll()    (the kitchen)
   -> jpa.findAll()                        (the object Spring made)
   -> Hibernate builds the SQL: select ... from stock
   -> H2 (memory now, Postgres on disk later) returns rows
   -> Hibernate turns rows into Stock objects (uses the empty constructor)
   -> back up the chain, and Spring turns the list into JSON

6. WHO DOES WHAT
   My interface   : names the entity and the methods I may call
   Spring Data    : writes the code for those methods
   Hibernate      : turns calls into SQL and rows into objects
   H2 / Postgres  : stores the rows

7. FACTS TO REMEMBER
    - Spring only creates classes that have @Repository, @Service, etc.
    - H2 lives in RAM, so its data is gone when the app stops.
    - Postgres lives on disk, so its data stays. Then I won't need the log file
      to keep stocks, but the log idea comes back later for the "black box".
    - The log file never records table creation. Hibernate creates the table.

docker run flag            compose key
--name stockpulse-db   ->  container_name
-e POSTGRES_USER=...   ->  environment:
-p 5432:5432           ->  ports:
(volume)               ->  volumes:  (keeps data outside the container)
postgres:16            ->  image:

i dont get this one in here so here is the flow of the files ust in case.
RegisterRequest: the shape of the incoming JSON.
UserService: "no duplicate names, hash the password, save".
AuthController: "take the request, call the service, send 201 or 409".
AppConfig: it creates the encoder that UserService needs.


redis:
nx - means don't override if it exists.
xx - means override no matter exists or not.
mget or mset - it is to do multiple things in a go.
blpop, brpop - it is there to remove but with a timer so in case the list is empty then it will wait and check for the existence for that specific amount of time and then it will simply leave with null.
for a list to treat like a queue - do lpush and rpop.
for a list to treat like a stack - do lpush and lpop.
lrange message(list name) 0 -1 (0 to last) to get the complete list.

The popup you got in Chrome was httpBasic, and Chrome kept sending the same username and password until you cleared it. Moving your clock forward changed nothing, because Basic Auth has no expiry and the server only checks what arrives.

Issued at, expiry, subject and all are the things which known after opening the token and that is under Claims.
The link is JpaRepository<WatchlistItem, Long>. The first type in the brackets tells Spring which entity this repository handles. At startup, Spring follows a chain:

It reads WatchlistItem from the brackets.
It sees that WatchlistItem has @Entity, so it knows this class is a table. The table's name is watchlist_item, the one you saw in Postgres.
It reads the fields of that class: id, username, symbol. Those are the columns.

@ScheduleEnabling in the main file above the @SpringBootApplication
@Scheduled(fixedDelay = 5000) // This will go silent if the @EnableScheduling is not in the main, no error and all just silently ignore the @Schedule in here
and with this the @Service will be bez the scheduled is working only by those objects which are created by spring itself.


Jackson is responsible for the conversion of the java objects to JSON. This is not the only library but the spring uses it as default.
In this s and stock : .map(s->ResponseEntity.status(HttpStatus.CREATED).body(s)) s is correct bez the stock is from the postman and that will leave the symbol empty.

@controller is to show the page and without the response body any kind of data that will be throw out will lead to errror so response body needs to be added so just combine them and the page will be shown with teh data as well but if all the mehtods are of response entity type that it will still work.