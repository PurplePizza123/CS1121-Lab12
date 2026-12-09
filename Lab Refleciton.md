# CS1121-Lab12

# Part 1: Favourite Lab

Part 1: The Team's Favorite Lab: Rock Paper Scissors
Describe the lab in at least one paragraph.

Then, each team member should contribute two paragraphs describing what they like about the lab and what they learned from it.

Our favourite lab was the Rock Paper Scissors lab. This lab had us create a Rock, Paper, Scissors game that we played against the computer. We had to use scanners to read the user's input. We also had to use random numbers in order to create a random output from the computer. Then we had to print out the result.

Callum - I enjoyed the Rock, Paper, Scissors lab a lot because it took something I knew well and allowed me to adapt it into code. This helped me realize the applications of code better and was overall really enjoyable because we were able to actually play with our creation which was quite cool.
I learned more about how to log data using this lab along with how to get random numbers from the computer to have it try to counter our moves. I also learned more about code due to my partner creating a rigged mode because it allowed me to see the difference between random directly countering us for the computer's response.

Ian - I enjoyed the Rock, Paper, Scissors lab because it allowed me to use my programming experience in order to have more fun with it. I enjoyed making a “rigged” mode where the computer would, based on what you typed, choose a response that beat yours. I had a way so it was toggleable in the code via a variable, and it was not displayed to the user if it was in rigged mode or not.

I also learned a lot more about scanners considering I had never really had to use scanners before. I had never really made a programme that took its primary/only feedback from variable terminal commands, other than printing a string. It was cool to see the integration between front end and what could barely be described as back end development.

Copy the entire lab into the document, and add your code solutions to the repository as well.

 Introduction
This lab will give you some practice with using Strings, input, and Random.
Objectives
Review format strings with various format specifiers
Get user input using Scanf
Create interactive programs with Random
Problem 1
Predict
There are some errors in the Problem1.java class provided. Where do you think the errors are?
Run
Try to run the program. Look at the output and, in your own words, describe what it's saying.
Investigate
Fix the bugs in the program. It should iterate over every character in the given input.
Modify
Recall the following format specifiers:
%s formats a string
%d formats an integer or long
%f formats a float or double
%c formats a character
Modify the wordStats method.
Print the following message for each character:
"The _th character that is _ of the way through _ is _"
for example, the input "dog" would print:
"The 1th character that is 0.33 of the way through dog is d"
"The 2th character that is 0.67 of the way through dog is o"
"The 3th character that is 1.00 of the way through dog is g"
Check-in 1
Complete the check-in. Be prepared with the following:
Where were the errors in the program?
In your own words, what did the error message mean?
Show the code of your modified program and run it.
https://docs.google.com/forms/d/e/1FAIpQLScf9UCQkvD6mQyjbUFuArKLPu2y96qYktxZpRe4fdT9w2-D1g/viewform?usp=dialog
Problem 2
Create
Download the RockPaperScissors.java file. You'll be programming the following method:
public boolean rockPaperScissors()
In this method, initialize a list of strings with the following values:
{"rock", "paper", "scissors"}
Ask the user to input either rock, paper, or scissors.
Choose a random number from 0-2, and use the resulting rock, paper or scissors value from your string array to compare it to their input.
If they win, return true. If they lose, return false
Have the user keep playing until they either win or lose.
Fill out the javadoc comments in the file.
HINT: It may be easiest to put all the logic for your method in an infinite loop. Doing nothing will restart the loop, while returning true or false will exit the loop with a value.
You can read about random at https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Random.html
Reflection Document
Complete the reflection document, filling out the answers to Problem 1 in addition to the following:
Are there any programs we have done in this course so far that could be improved with user input? What are they?
Are there any new types of programs that user input or randomness can be used to program?
Check-in 2
Complete the check-in. Be prepared with the following:
Show the code of your program.
Run the program.
Are there any programs we've covered that can be improved with user input?
Are there any programs you can create with user input or randomness that you couldn't before?
https://docs.google.com/forms/d/e/1FAIpQLSfqXuifzwEoVI_URGxpjuY9nnX0oMKgXQxmGP8MyjBj3dQ75w/viewform?usp=dialog
Submitting your Work
The following files should be submitted in the zip file:
Week11LabReport.pdf
Problem1.java
RockPaperScissors.java
Flash Cards
Last week we took the exam. This week, make flash cards that either focus on problems you had difficulty answering on the exam, or questions involving random or scanners.. Follow the same process as in the past to make your flash cards: make 3 questions each separately, then choose the best three and make one submission for the group.
https://docs.google.com/forms/d/e/1FAIpQLScYgDFQx_rWZYJF_dzIlml1BceCJh-LScSVX88RKaWhoi3Jsw/viewform?usp=dialog
Extra Challenge Problem
Modify your rock paper scissors program. Whenever the player wins or loses, ask if they want to keep playing best x out of y - so the first time would be a single round, then best 2 out of 3, 3 out of 5, and so on. If they decide not to keep playing, print their result.

# Part 2: Redesign a Lab

Select a lab that your team didn't particularly care for. 

Our least favourite lab was Lab 11: File Manipulation Conflicts.

Redesign the lab or create a new lab that creatively covers the same weekly topic.

I would try to integrate this lab with a new lab that uses git. We would have liked it if it didn’t feel as forced to get a confilct. One solution could be having two separate small programs for us to do at the same time and try to have us push them to the same repo. The way the lab was set up felt very forced and robotic in a way that the others did not. I felt that it didn’t fully get behind the root cause of merge conflicts.

Your lab should include at least 3 critical thinking questions,
How would you prevent merge conflicts in the future?
What do you think Github brings to the table; how is it useful?
What would happen if there was no merge conflict and anyone could override anything without noticing.

 one debugging problem with provided code,
Our debugging problem would be fixing the merge conflict that will come from having the different names.

 and one problem to start from scratch.0
Using the main.java file provided, one partner needs to create Rock, Paper, Scissors in that file and the other partner should create Rock, Paper, Scissors in their own file but name rock paper and scissors differently, for example: boat, plane, car.

Check in 1:
Showing each partners code
Describe your code to the TA.

Check in 2:
Why did the merge conflict occur
Showing that there is no more merge conflict
Show commit history in git

Flash card topics:
Create one flash card reviewing one tricky subject encountered when creating the rock paper scissors file.
Create two flash cards that discuss how to manage a git repo and mitigate merge conflicts

# Part 3: Reflect on your teamwork

We learned that teamwork is very important both just in general day to day life, but specifically while coding. Teamwork helps everything go by faster and having multiple people helps with the overall knowledge for coding something because each one of us could help more with specific parts of the programs and labs we were doing. It was also helpful having two different people working on the same thing at the same time because we could bounce off each other with ideas or things we know whenever the other got stuck and it overall led to needing much less time to complete our labs, and an increase in understanding for what we did because of this connection.

Teamwork was especially important when working through challenges. We experienced several challenges this semester and being able to work together as a team to overcome them rather than fighting for who had a better idea was very helpful in productivity and lowering time spent. From the paper airplane lab onward, we were able to tackle challenges together, rather than separate entities. Creating this bond with each other has allowed us to work much more productively and share ideas with each other without a fear of being shot down by the other. This has also led to our quickness that we completed labs with. 

If we didn’t have lab partners this class would have been very different. Without having a lab partner this class would have been much harder to get through due to having to dive into javadocs a lot more and I believe I would have to take home my lab work much more often. Having a teammate was definitely the right choice, and although I was first under the impression that having a teammate would only slow me down and make this class annoying, I learned that going forward it will be difficult to code and figure out problems alone.

 One thing we struggled with when it came to teamwork was problems with merging our code which became apparent with the last couple labs because having to put together our code from two different devices was much more difficult than we previously thought because before we were just coding for our own devices. Another issue we had was different technical problems from out different devices, with one of us having big problems getting Github to sync properly, and the other having their terminal disappear without being able to get it back, but it the end to to teamwork we were able to both solve our technical issues and not even be slowed down much by them with us both working together in tandem.
 
One way that we can improve our teamwork ability beyond this semester is by being supportive in future groups and utilizing peoples knowledge to enhance where we don’t know as much and giving our knowledge to people who don’t share it. This semester one of us had more programming experience than the other lab partner and it was helpful to be able to teach the other and help them learn all while reinforcing my knowledge resulting in a more positive learning experience for both parties. 

Another way to improve teamwork abilities beyond this course is by connecting with group members outside of a specific lab setting. We did this by walking back to our dorms together and talking outside of our labs. It allowed us to connect with each other better than just being lab partners. This is important to keep in mind for future lab groups because in order to obtain the most productivity you have to kinda like each other and be able to get along outside of the high stress environment of a lab.
