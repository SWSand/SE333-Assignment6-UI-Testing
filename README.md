# SE333 - Assignment 6 - UI Testing with Playwright

[![Playwright Tests](https://github.com/SWSand/SE333-Assignment6-UI-Testing/actions/workflows/playwright.yml/badge.svg?branch=main)](https://github.com/SWSand/SE333-Assignment6-UI-Testing/actions/workflows/playwright.yml)

### [Gitub Repository Link: https://github.com/SWSand/SE333-Assignment6-UI-Testing.git](https://github.com/SWSand/SE333-Assignment6-UI-Testing.git)

## GitHub Actions
This project contains Continuous Integration for the automation of running Playwright testing when the event of pushing to main occurs.

- Workflow file located in `.github/workflows/playwright.yml`
- All tests pass upon completing auto run
- A video is also recorded and saved at `/videos`

## Reflection

Initially, the manual way of testing took more leg work to read through some documentation, analyze the tool UI itself, and run several trial tests of clicking around to get familair with the way it would generate tests or code. It was not very clear at first what clickign around a certain button or area was doing versus directly on the button. It took several attemps while slowly stepping through the requirements to get every box ticked correctly because it could distinguish a whole section over a single line of text or button. This made it easy to fail or rather confuse the output it was actually checking for compared to the intended selection. It seems overall robust which is good but also could be tedious trying to find the right spot to click for the right thing you're looking for.

I also tried diving it into sections following the instructions where it is split into parts. When doing it this way, I found it to be less consistent with how the tests ran as opposed to do one full recording and continuing from one step to the next. This may have been partly user error or understanding the product better to make use of it but ended up making one full run at a time to which resulted in a cleaner and more often succesfull test run. This could be veyr annoying for longer runs but doable.

While it took some time to manually run through it comfortably, setting up the MCP for palywright in VSCode went fine intially. The getting started was fast, but the execution of the testing by the LLM was immediately having issues to run or pass at all. It took several iterations of prompting and providing guidance to refactor based on the failures to get closer. At times, it seemed to get clsoer down the line of tests, but eventually it would go off the rails and compeltely fail at the start or randomly throughout the tests it kept modifying. Several times, it froze upon waiting for the CLI test run results so I had to stop the current work it was doing and prompt it with feedback adn details of the commands it executed. Ultimately, after battling through prompting and guidance, it could not seem to pass the tests entirely. I think this has to do with the what I mentioned earlier that there is overlapping and very close trigger boxes that when clicked, it can give code you are not expecting or looking for which is makign it more difficult for this tool to be precisely used by an LLM. Lastly, I provided more hand holding and prompted with longer conversations that eventually had passing tests. It helped when I referenced my own code that was passing, although it was clear what could be changed to help pass, it struggled to rely on my code and isntead tried its own way more often thatn not. This wasn't very consistent for me and felt it was not as reliabel as doing it manually in my experience. 