# SOA Project 

![Diagram of the services](./Services-Diagram.png)

Project for the course **Service Oriented Architecture**.

Its a notes app where you can login/register & create your own notes. 
The be is built using microservices, and the frontend is built using micro frontend architecture.

Implemented functionalities:
1. Web server exposing secured REST services, and using internally **5 custom microservices** 
   - Expose a **secured REST api** 
   - Scalability: used **nginx** as a load balancers 
   - Communication
     - used **RabbitMQ** as a message broker 
     - used event streaming with **Kafka** 
     - use a **FaaS** with AWS Lambda 

2. Web app consuming the **REST services** and receiving **server side notification**s
   - use **micro-frontend architecture**

3. Used **docker** containers to deploy the solution

4. **Documentation** - diagram describing the system presented above
            
5. Created a **tutorial** on how to implement micro-frontends available [here](https://github.com/andreea-lipan/cozy-desk-micro-frontends)

## Application UI

![Auth-Screen.png](Auth-Screen.png)
![Notes-Screen.png](Notes-Screen.png)