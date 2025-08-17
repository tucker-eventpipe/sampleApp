## Test app for mongo issue
This app reproduces a could the issues serializing to mongo, see the stack traces below.

### Setup locally
1. For mongo db run  
```bash
docker-compose -f ./mongo.yml up -d 
```
2. Open up the TestStartupService, where the test code is
3. Run the app with the run task under application
4. Note the exception
5. 5 shutdown the mongo instance

```bash
docker-compose -f ./mongo.yml down
```
