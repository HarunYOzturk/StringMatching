Homework 2 Report – Tunahan Çoban 22050111010
1-Boyer Moore Implementation
I looked into how the Boyer-Moore algorithm works before writing it. When I tried to write it on
my own, I struggled to make it good enough, and it even looked like the Naive algorithm in some
places. I rebuilt the algorithm with some help, but then I hit a Unicode error, so I had to expand
the table. This made the algorithm slower because of the setup costs. To fix that, I created the
array just once and used the Arrays.fill method to set the values to -1, which saved some time.
2- This algorithm is a mix of Raita and Sunday. While we use the Sunday algorithm for the shift
table, we use Raita to look at the first, middle, and last characters. Checking these three
characters really adds some serious speed to our algorithm. If there isn't a match, we do quick
shifts with the Sunday algorithm. On top of that, thanks to the initial checks in the code, we also
pick up speed in special cases.
3- In the PreAnalysis section, I looked at things like string length, pattern length, and whether
there were any repeating prefixes. regarding text length, I checked if it was between 800 and
1000 for Boyer-Moore, and over 1000 for GoCrayz. Honestly, GoCrayz is faster in both cases,
but I made this choice just so I could use all of them. For Naive, I checked if it was under 512,
because 512 characters really isn't that many words. That way, the setup cost stays low and the
algorithm runs faster.
4- When I analyzed the results, I noticed that Boyer-Moore didn't take first place in any of them.
It was actually winning with long patterns, but we built a better algorithm in GoCrayz. On top of
that, I was even more surprised by how fast Naive worked in so many cases. Also, in the
Student Choice algorithm, no matter how much I tweak the limits, it almost always ends up
picking Naive. I actually wrote it to select Naive for short texts, GoCrayz for long texts, and
Boyer-Moore for really long ones, but because of the test cases, Naive keeps getting chosen
even though the other algorithms perform better in different areas.As for the test results, while
Naive won in many cases, GoCrayz performed well in areas like long pattern, long text, single
character pattern, and longer than text.
5- To be honest, I used StackOverflow and Gemini as sources. I asked questions about how the
algorithms work to understand them better. I couldn't figure out why my algorithm wasn't
working under certain conditions, so I asked Gemini about it. To be honest, I asked Gemini for
help regarding the GoCrayz algorithm. Whenever I tried to write an algorithm from scratch, I
ended up writing something similar to Naive every time. When I tried to speed it up, I ran into a
lot of errors. So, I asked Gemini which two existing algorithms I could mix. While I was able to
write some of it myself, I did get help from Gemini again on how to apply the Riata part within
the Sunday shift logic.6- I tried to implement the Good Suffix rule for Boyer-Moore in the assignment, but I barely
made any progress. I really struggled to wrap my head around it even after doing some
research, so I couldn't include it. As for GoCrayz, honestly, I couldn't have implemented it
without help. Because of that, I can't say I have a full grasp of the algorithm I wrote there. Also,
due to a mix of a busy schedule and a bit of my own laziness, I crammed the assignment into
the last three days. The last thing I want to add is that by examining the code, I got a better
understanding of which algorithm works better in different String Matching scenarios and why.
Thank you for that.