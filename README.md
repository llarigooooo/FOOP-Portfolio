# [Lencil Deanne M. Larigo]: FOOP Portfolio

>  A Grade 12 Pre Cs learner who likes learning coding with Java and Python. 

**School:** Ateneo de Davao University Senior High School
**Course:** Fundamentals of Object-Oriented Programming (Java)
**School Year:** 2026-2027

---

## About Me

Hi! I'm **[Lencil]** a Grade 12 student who is eager to learn new things and develop my skills, especially in technology. I hope to pursue Information Technology in college to gain more knowledge about programming, computer systems, and other areas of technology while preparing myself for future career opportunities in the field.

---

## Contents

- [My Programs](#my-programs)
- [My Journey in Pre-CS](#my-journey-in-pre-cs)
- [What I Learned in Each Topic](#what-i-learned-in-each-topic)
- [Final Reflection](#final-reflection)

---

## My Programs

| Folder | Hurtado tile | What's inside |
|---|---|---|
| [01-Java-Basics](01-Java-Basics) | Topic 1 | Variables, operators, print format, user input, WW1 and ST1 programs |
| [02-Control-Structures](02-Control-Structures) | Topic 2 | If-else, switch, loops, nested loops, WW2 and PT1 |
| [03-Methods-and-Arrays](03-Methods-and-Arrays) | Topic 3 | Methods and one-dimensional arrays |
| [04-Classes-and-Objects](04-Classes-and-Objects) | Topic 4 | Classes, objects, constructors, encapsulation |
| [05-Inheritance](05-Inheritance) | Topic 5 | Extends, super, overriding |

---

## My Journey in Pre-CS

### Before and after
Before this strand, I thought programming was difficult and complicated because it involved writing codes and solving problems that seemed confusing to me.

Now, programming for me is a challenging but enjoyable learning experience that helps me develop my problem-solving skills, think logically, and understand how technology works.

### The program I'm proudest of
The program I'm proudest of is the CoopItem inheritance activity. Even though I found it difficult and struggled with some parts of the code, especially using parentheses and creating separate Java files, I'm proud that I didn't give up and managed to finish the program successfully.


### The program that almost made me give up
The program that almost made me give up is also the CoopItem inheritance activity because I struggled with understanding the proper use of parentheses (), especially when writing constructors, methods, and calling super(). I also got confused about where to create the three separate .java files needed for the activity. It was challenging at first, but through patience and practice, I slowly understood how the classes work together and managed to complete the program.


---

## What I Learned in Each Topic

Write one short reflection for every Topic tile in Hurtado, in the same order. Use the same three bullets each time.

### Topic 1: Java Basics
- **What I learned:** I learned how to use different data types in Java, such as String, int, char, double, and boolean. I also learned how to declare variables, use the final keyword for constants, and display information using System.out.println().

- **What was hard, and what helped:** The Profile Card activity was challenging for me because I got confused about how to properly declare and display variables. I also had difficulty understanding the difference between regular variables and constants. What helped me was reviewing the examples from our lessons and practicing how to write the code until I understood it better.

- **My best program here:** [Variables and Data Types - Larigo.java](<01-Java-Basics/Variables and Data Types/Larigo.java>)

### Topic 2: Control Structures
- **What I learned:** I learned how to use a for loop to repeat instructions based on the number of days entered. I also learned how to use accumulators and counters to calculate the total steps and count how many days reached the 10,000-step goal. Additionally, I practiced calculating averages and displaying decimal values using printf().

- **What was hard, and what helped:** I learned how to use a for loop to repeat instructions based on the number of days entered. I also learned how to use accumulators and counters to calculate the total steps and count how many days reached the 10,000-step goal. Additionally, I practiced calculating averages and displaying decimal values using printf().

- **My best program here:** [Daily Step Tracker - Larigo.java](<02-Control-Structures/Looping Statements (For, While, Do While)/Daily Step Tracker/Larigo.java>)

### Topic 3: Methods and Arrays
- **What I learned:** I learned how to declare and initialize a fixed-size integer array in Java (int[] favoriteNumbers = new int[5];) and use Scanner inside a for loop to store user input sequentially. I also learned how to iterate through the array a second time to display the stored values while adjusting the zero-based index (i + 1) so the output reads naturally from 1 to 5.

- **What was hard, and what helped:** During the **Favorite Numbers Array activity** (`Larigo.java`), the hardest part was figuring out whether to include a visible `System.out.println` prompt before the `Scanner` input loop, since adding extra text could cause an output mismatch with the exact Sample Output. Reviewing the sample input and output requirements closely and seeing how `sc.nextInt()` handles input line-by-line without needing extra prompt text for automated grading helped me keep the code clean and match the expected output format accurately.

- **My best program here:** [Hands-On Activity - Larigo.java](<03-Methods-and-Arrays/Hands-On Activity/Larigo.java>)

### Topic 4: Classes and Objects
- **What I learned:** I learned how to structure a custom Java class (CoopItem) using encapsulation—keeping attributes private and exposing them safely through a constructor, getters, and a conditional setter (setPrice) that prevents invalid values (price <= 0). I also learned how to format currency output to two decimal places using System.out.printf("Price: P%.2f%n", price) and connect two separate Java files (CoopItem.java and Main.java) by instantiating and updating an object.
- **What was hard, and what helped:** During the School Coop Item (CoopItem & Main) OOP activity, the hardest part was making sure showInfo() formatted the price to two decimal places (P35.00) without breaking line spacing across the three printed lines, as well as coordinating the exact method call sequence between CoopItem.java and Main.java without adding extra console prompts. Using System.out.printf with %.2f%n for clean newline formatting and double-checking each requirement against the Sample Output helped ensure both files worked seamlessly together.
- **My best program here:** [School Coop Item (CoopItem.java & Main.java)](<04-Classes-and-Objects/School Coop Item>)

### Topic 5: Inheritance
- **What I learned:** I learned how to use inheritance in Java with the extends keyword to share common fields (name and price) and methods from a parent class (CoopItem) to specialized child classes (Uniform and Book). I also learned how to call the parent constructor using super(name, price), reuse parent output logic via super.showInfo() inside @Override methods, and validate string inputs with .equals() inside setters like setSize().
- **What was hard, and what helped:** During the School Coop Inheritance (CoopItem, Uniform, and Book) activity, the hardest part was structuring the child constructors so super(name, price) is called first while validating size through setSize(size), and making sure showInfo() was overridden without duplicating the Item and Price print statements. Following the step-by-step pattern from the lesson (Person, Student, and Teacher) and verifying the exact error message string against the Sample Output helped keep all three classes clean and accurate.
- **My best program here:** [School Coop Item (Inheritance) - All Classes](<05-Inheritance/School Coop Item (Inheritance)>)
---

## Final Reflection

### Did Pre-CS help me choose my college course?
Yes, Pre-CS helped me choose my college course because it introduced me to programming and the different aspects of technology. Through the activities and lessons, I became more interested in computers and realized that pursuing Information Technology in college would be a good path for me.

Am I more sure or less sure about taking CS or IT? Did I start thinking about another course? Why?
I am now more sure about taking Information Technology because Pre-CS helped me understand the basics of programming and develop my interest in technology. Although I experienced challenges along the way, these helped me realize that I want to learn more about computers, programming, and how technology can be used to solve real-world problems.


> There is no wrong answer here. Finding out that programming is not for you is just as useful as finding out it is.

### My advice to an incoming Grade 11 Pre-CS learner
My advice to incoming Grade 11 Pre-CS learners is to be patient with yourself and don’t be afraid to make mistakes. Programming may seem difficult at first, but with practice, determination, and a willingness to learn, you will gradually improve. Remember to enjoy the process and never give up easily!

