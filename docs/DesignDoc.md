---
geometry: margin=1in
---
# PROJECT Design Documentation

> _The following template provides the headings for your Design
> Documentation.  As you edit each section make sure you remove these
> commentary 'blockquotes'; the lines that start with a > character
> and appear in the generated PDF in italics but do so only **after** all team members agree that the requirements for that section and current Sprint have been met. **Do not** delete future Sprint expectations._


## Team Information
* Team name: 8H
* Team members
* Arturo Tejada
* Jay Wong
* Lucas Oyen
* Johnathan Lee
* Kiefer Wong


## Executive Summary
  
#### Problem Statement
Substance addiction is a problem faced all over the world, with over 16.7% of Americans over the age of 12 having battled a substance use disorder in the past year. With this many people suffering, we have to find a way to provide support.

#### Proposed Solution
We create a website that allows people to donate to our cause through directly buying the supplies we need to provide aid. Users will be able to:
* See a cupboard of items that directly correlate to our cause
*  Add items from the cupboard to their own basket
* Log-in to an account to track items within their basket

#### Value
Because users will be able to see exactly what their contribution is going to, they are more likely to donate more to our cause. It would also allow a degree of transparency that builds trust. This website would provide a large boost in donations with a easy UI that allows for intuitive navigation. 

#### Conclusion
The problem of substance addition is a bug issue and this website will help combat it. Easy user interfaces and persistence between log-ins will make donating to out cause easier and increase support. 

### Purpose
>  _**[Sprint 2 & 4]** Provide a very brief statement about the project and the most
> important user group and user goals._

The purpose of this project was to understand BackEnd development through Sprint Boot, REST API, and CRUD operations as well as FrontEnd Development through angular while in the process of utilizing the Agile software development process through things like sprints and scrum.
### Glossary and Acronyms
> _**[Sprint 2 & 4]** Provide a table of terms and acronyms._
 
| Term | Definition |
|------|------------|
| SPA |Single Page Application|
| UI  |User Interface|
| DAO  |Data Access Object|
| Persistance |Stores data for the application|
| Model  |Core data of the application|
| Service |Backend Logic layer|
| API |Application Programming Interface|
| MVC |Model View Controller|
| FrontEnd |Part of applciation that interacts with user|
| BackEnd |Part of applciation that handles data and logic|


## Requirements

This section describes the features of the application.

> _In this section you do not need to be exhaustive and list every
> story.  Focus on top-level features from the Vision document and
> maybe Epics and critical Stories._

### Definition of MVP
The minumum viable product for this website will allow the user to login as an admin or helper. As a helper, you are able to view, add, and remove a certain amount
of needs from your basket and check out. As an admin, you are able to view, create, update, and remove needs from the cupboard.

### MVP Features
 - Create New Need
 - Update a Need
 - Get Need/s
 - Delete a Need
 - Log in as a helper/admin
 - Checkout needs

### Enhancements
 - Needs Notification
 - Progress bar for Need goals

## Application Domain

This section describes the application domain.

![Domain Model](domainmodelswen261.png)

This domain model illusrates all the components that exist within our U-fund store and how they all interact with one another to function properly. There are two types of users that can exist, that being either a helper or an admin to which can login to the store by entering a username and password which the server would validate the credentials of by making sure such matching username and password exists with the users JSON file. New accounts for helpers can be created on the login page to where they can create a new username and password for thus being able to login into that new account as well. Helpers have the ability to add needs that are viewable on the helpers ui page to their own basket to which they can then checkout. Admins on the other hand do not have access to their own basket but instead have the ability to create, update, and edit needs while being able to view the cupboard which holds all the needs and seeing their changes of the needs in the cupboard happen in realtime on the admin ui page. When a new need is created, removed, or edited, all helpers and other admins will be notified of the changes. The data of all the needs that are availible to helpers are of course stored within the cupboard whose content can be read and written through file I/O programming and changes can be made to it by admins. When new needs are created, admins also have the ability to write a description for the need and also give the need they made a priority level to show users what needs are specifically most wanted at the moment in order to help substance addicted individuals. Helpers also have the ability to logout of their account when they are finished with their session.

## Architecture and Design

This section describes the application architecture.

### Summary

The following Tiers/Layers model shows a high-level view of the webapp's architecture. 

![The Tiers & Layers of the Architecture](architecture-tiers-and-layers.png)

The web application, is built using the Model–View–ViewModel (MVVM) architecture pattern. 

The Model stores the application data objects including any functionality to provide persistance. 

The View is the client-side SPA built with Angular utilizing HTML, CSS and TypeScript. The ViewModel provides RESTful APIs to the client (View) as well as any logic required to manipulate the data objects from the Model.

Both the ViewModel and Model are built using Java and Spring Framework. Details of the components within these tiers are supplied below.


### Overview of User Interface

This section describes the web interface flow; this is how the user views and interacts with the web application.

> _Provide a summary of the application's user interface.  Describe, from the user's perspective, the flow of the pages/navigation in the web application.
>  (Add low-fidelity mockups prior to initiating your **[Sprint 2]**  work so you have a good idea of the user interactions.) Eventually replace with representative screen shots of your high-fidelity results as these become available and finally include future recommendations improvement recommendations for your **[Sprint 4]** 

The user first visits the login page where they can input their login credentials. If they are logged in as a helper, they are directed to the helper page. This is the same for a user that has admin credentials.

### View Tier
> _**[Sprint 4]** Provide a summary of the View Tier UI of your architecture.
> Describe the types of components in the tier and describe their
> responsibilities.  This should be a narrative description, i.e. it has
> a flow or "story line" that the reader can follow._
Upon entering the website, a user will be viewing the login page which contains input boxes for username and password as well as a login button and a button to create a new user. Displayed on every page is a progress bar that tracks all the money raised by C.H.U.D as well as a log that displays all the recent purchases by helpers at the bottom of the page. Upon verification of login credentials of a helper account, the user will be directed to the helper page where they will see a list of needs to which they can add the needs they want to their basket which displays the items they added and the total cost of all their needs. Items can also be removed from the basket. There is also a checkout button which will clear the basket when pressed. Upon verification of login credentials of an admin, the admin will be directed to the admin page where they will see the cupboard and a box where a need can be created, edited and removed by inputting things like name,cost,description, and id. 
> _**[Sprint 4]** You must  provide at least **2 sequence diagrams** as is relevant to a particular aspects 
> of the design that you are describing.  (**For example**, in a shopping experience application you might create a 
> sequence diagram of a customer searching for an item and adding to their cart.)
> As these can span multiple tiers, be sure to include an relevant HTTP requests from the client-side to the server-side 
> to help illustrate the end-to-end flow._
![Sequence Diagram #1](Sequence_Diagram1.png)
![Sequence Diagram #2](Sequence_Diagram2.png)
> _**[Sprint 4]** To adequately show your system, you will need to present the **class diagrams** where relevant in your design. Some additional tips:_
 >* _Class diagrams only apply to the **ViewModel** and **Model** Tier_
>* _A single class diagram of the entire system will not be effective. You may start with one, but will be need to break it down into smaller sections to account for requirements of each of the Tier static models below._
 >* _Correct labeling of relationships with proper notation for the relationship type, multiplicities, and navigation information will be important._
 >* _Include other details such as attributes and method signatures that you think are needed to support the level of detail in your discussion._

### ViewModel Tier
> _**[Sprint 1]** List the classes supporting this tier and provide a description of there purpose._

* NeedsController
>This Controller handles all pull, post, push, and delete requests regarding Needs objects within the cupboard. It allows for mass data retrieval as well as specific indexing. Utilizes functions from the NeedsFileDAO to relay backend data in the form of Response Entities

* UsersController
> This controller is responsible for managing login, and user basket operations. It makes sure a username and password is valid when called for loggin in. Additionally, it manages the user basket functions, relaying information regarding the user's basket that is stored in a map.


> _**[Sprint 4]** Provide a summary of this tier of your architecture. This
> section will follow the same instructions that are given for the View
> Tier above._
* Need.Service
> This service communicates with the NeedsController to provide information on available to the progress, basket and cupboard components. It presents the data as observables to invoke real time updates to the UI.

* TotalController
> This controller serves one purpose. It is to relay information regarding the quantity of money donated since the most recent goal being set.


* Login.Service
> This service communicates with the UsersController to preform tasks such as logging in, retreiving the basket, and adding/removing items from the basket. 

* Update.Service
> A service that doesn't interact directly with a controller. Its purpose instead is to return objects within the program as observable objects. This is meant to allow real time interaction between admin and helper elements. This makes it so that elements altered/added from the admin side are updated for the helper in real time. 

> _At appropriate places as part of this narrative provide **one** or more updated and **properly labeled**
> static models (UML class diagrams) with some details such as associations (connections) between classes, and critical attributes and methods. (**Be sure** to revisit the Static **UML Review Sheet** to ensure your class diagrams are using correct format and syntax.)_
> 
![Replace with your ViewModel Tier class diagram 1, etc.](model-placeholder.png)

### Model Tier

User.java - represents the user logging in and their credentials such as their username,password, and if they're an admin or not.
Need.java - Represents items that can be added to the basket by users and has attributes such as name, description, and priority.
UserDAO.java - an interface that defines the CRUD operations for User objects.
UserFileDAO - Implements UserDAO and provdies implementation of loading the user data from the user JSON file.
NeedsDAO - Interface that that defines methods for Need objects such as createNeed() or getNeeds()
NeedsFileDAO - Implements the NeedsFileDAO and provides implementation for functions such as createNeed(), getNeeds(), findNeeds(), etc.
> _**[Sprint 2, 3 & 4]** Provide a summary of this tier of your architecture. This
> section will follow the same instructions that are given for the View
> Tier above._

The model tier of the architecture is very important as it essetnially manages all the data of the project as it consists of of classes such as User.java and Need.java which define who is logging in and the items they can interact with once into the website. Other classes like UserDAO and NeedDAO allow for the methods of the users and needs to be functioning correctly as they would include methods such as login (which verifies a user's credntials), adding a need to basket, and removing a need from a basket. The logic in the DAO classes of user and need allow for interaction with the JSON files of both of them which would be constantly updated as more user interaction happens within the webdite. Overall, the tier handles needs and users data management to allow interaction with the website.
> _At appropriate places as part of this narrative provide **one** or more updated and **properly labeled**
> static models (UML class diagrams) with some details such as associations (connections) between classes, and critical attributes and methods. (**Be sure** to revisit the Static **UML Review Sheet** to ensure your class diagrams are using correct format and syntax.)_
> 
![Replace with your Model Tier class diagram 1, etc.](modelimagesprint2.png)

## OO Design Principles

> _**[Sprint 1]** Name and describe the initial OO Principles that your team has considered in support of your design (and implementation) for this first Sprint._
Single Responsibility, Open/Closed, Low coupling, Controller
> _**[Sprint 2, 3 & 4]** Will eventually address upto **4 key OO Principles** in your final design. Follow guidance in augmenting those completed in previous Sprints as indicated to you by instructor. Be sure to include any diagrams (or clearly refer to ones elsewhere in your Tier sections above) to support your claims._


Sprint 2 OO Principles used:
Single Responsibility: 
Within our project we made sure to stay true to the Single Responsibility principle through classes such as User.Java,Need.java,  and UserFileDAO.java being prime example. All of these classes have their own single and defined purpose and responsibility within the code. For example, the User class has the responsibility of defining what a User object is as well as having a constructor for it and giving it an username, password, and boolean on weather or not the user is an admin. The Need.java class also has the single responbility of defining what a need is including the need's name,id,priority, and description to which the class will be continuously used throughout the project for implementation in other classes. The UserFileDAO class represents the single responsibility principle through how it essentially handled the implementation of the UserDAO interface's methods and was able to successfully allow access to the Users JSON file to be read and edited by creation , deletion, and logging in of users. 

Controller:
Within our project we made sure to stay true to the Controller principle through both our NeedsController and UsersController classes. Both these classes handled user input and coordinated actions between the Model and View. The NeedsController class in particular would handle all HTTP requests related to managing needs objects to which would allow endpoints for getting the needs, the id of a need, searching, creating, updating, and deleting needs thus abhering to the Controller principle. Likewise, the UsersController class woild handle all HTTP requests relating to managing user objects to which would allow endpoints for getting users, deleting users, creating new users, and logging users in or verifing that their corresponding usernames and passwords exist within the users JSON file. Thus, this class also abhered to the Controller principle. 

Open/Closed:
We ensured that our projects followed this principle by making sure that the code that we have written is reviewed and tested so that we do not have to modify the code any further. We have used abstract classes to help us achiehve this principle by defining functions that are needed for our classes before we implement them. Our team has ensured that our code is well written and verify that the code works through testing to ensure that no more modifications to existing code are necessary. This allows us to follow the Open/Closed principle.

## Static Code Analysis/Future Design Improvements
> _**[Sprint 4]** With the results from the Static Code Analysis exercise, 
> **Identify 3-4** areas within your code that have been flagged by the Static Code 
> Analysis Tool (SonarQube) and provide your analysis and recommendations.  
> Include any relevant screenshot(s) with each area._

> _**[Sprint 4]** Discuss **future** refactoring and other design improvements your team would explore if the team had additional time._
We would do a full refactor of the code for both organization and optimization. Specifically using more observables and other angular structures in the code to create a more robust backend. Add more tests to the backend to get better coverage throughout out codebase as well as adding comments to our codebase so that you can quickly understand the purpose and return of each method. Potentially we could also create a main page separate from the helper and admin page that users see before going to the login in page. 

## Testing
> _This section will provide information about the testing performed
> and the results of the testing._

### Acceptance Testing
> _**[Sprint 2 & 4]** Report on the number of user stories that have passed all their
> acceptance criteria tests, the number that have some acceptance
> criteria tests failing, and the number of user stories that
> have not had any testing yet. Highlight the issues found during
> acceptance testing and if there are any concerns._
![acceptance tests sprint 2](accepttests.png)
### Unit Testing and Code Coverage
> _**[Sprint 4]** Discuss your unit testing strategy. Report on the code coverage
> achieved from unit testing of the code base. Discuss the team's
> coverage targets, why you selected those values, and how well your
> code coverage met your targets._

>_**[Sprint 2, 3 & 4]** **Include images of your code coverage report.** If there are any anomalies, discuss
> those._
![sprint 2 codecoverage #1](codecoverage1.png)
![sprint 2 codecoverage #2](codecoverage2.png)
![sprint 2 codecoverage #3](codecoverage3.png)
![sprint 2 codecoverage #4](codecoverage4.png)
![sprint 2 codecoverage #5](codecoverage5.png)
## Ongoing Rationale
>_**[Sprint 1, 2, 3 & 4]** Throughout the project, provide a time stamp **(yyyy/mm/dd): Sprint # and description** of any _**mayor**_ team decisions or design milestones/changes and corresponding justification._

2025/02/23 Sprint 2:
The design and style for the frontend of the website was discussed:
The first page a user will see when on the website is the login page
To login, users must input a username and password that matches in the JSON file for users
If a user is helper then they are routed to the helper page where they can add needs to basket and checkout
If a user is admin they are routed to the admin page where they can edit the cupboard
A CSS file was made for the helper page to have a consistent style that would be used for the other pages

2025/03/10 Sprint 3:
The way in which we would implement our progress bar and needs log enhancements was discussed.
There will be two seperate json files to represent them both where they will both need their own backend files like persistence,DAO,FileDAO, and controller. 
The progress bar json file will be a double which increases by however much money is spend by a user when they checkout their items.
The needs logs json file will be a string of messages that is added to whenever a user clicks checkout to which the items they purchased will be logged as a string and will be shown in the needs log json file which is being displayed on the frontend on every page.

