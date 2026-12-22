# DemoQA Practice Form — Playwright Java ავტომატიზაცია

### რეკომენდებული ლოკატორები vs. CSS / XPath
რეკომენდებული ლოკატორები (getByPlaceholder, getByRole):  getByPlaceholder უფრო მდგრადია DOM-ზე,
ხოლო getByLabel ამ გვერდის ველებზე პირდაპირ არ მუშაობდა.
CSS / XPath (locator(...)):cssVsXpathTest-ში შედარებულია #userNumber CSS სელექტორი და
 //*[@id="userNumber"] XPath. ასევე გამოყენებულია #hobbiesWrapper > div.col-md-9.col-sm-12,
  #gender-radio-1, #hobbies-checkbox-2, #example-modal-sizes-title-lg და 
  .modal-content table tr:nth-child(...) td:nth-child(2) მოდალის ცხრილის უჯრების მისაღებად.

### filter() vs. ჩაშენებული ლოკატორები (Nested Locators)
**filter() + ჩაშენებული .locator(...): ელემენტებს ვფილტრავთ ტექსტით (setHasText("Reading") და setHasText("Sports")).
**პირდაპირი ჩაშენებული/სტრუქტურული ლოკატორები: მოდალის ცხრილში გამოყენებულია .modal-content table tr:nth-child(1) td:nth-child(2), nth-child(2), nth-child(4) და nth-child(7) კონკრეტული რიგისა და სვეტის წასაკითხად.

### Playwright-ის Web-First ასერციები vs. AssertJ ასერციები
**Playwright web-first ასერციები (assertThat(...)):გამოყენებულია hasValue(...), isChecked(), not().isChecked()
და hasText(...) შემოწმებებისთვის. ავტომატურად ელოდება და იმეორებს შემოწმებას,
სანამ UI ელემენტი სასურველ მნიშვნელობას ან სტატუსს მიიღებს.
**AssertJ ასერციები (Assertions.assertThat(actualValues)...):გამოყენებულია
List<String> კოლექციაზე (containsExactly(...) და allMatch(value -> value != null)),
რადგან უკვე წაკითხულ Java სიას პირდაპირ, ლოდინის გარეშე ამოწმებს.

### რატომ არ უნდა გამოვიყენოთ Thread.sleep()
Thread.sleep() ფიქსირებული დროით აჩერებს ნაკადს, რაც ტესტს ან ზედმეტად ანელებს, ან დროის არასაკმარისობისას მაინც
აფეილებს. Playwright-ის assertThat() და auto-waiting ავტომატურად ელოდება
მოდალის გამოჩენას და ტექსტის განახლებას, ამიტომ Thread.sleep() საჭირო არ არის.

### data-testid  data-test ატრიბუტები DemoQA Practice Form-ის კონტროლებზე
კოდში გამოყენებულ DemoQA Practice Form-ის კონტროლებზე data-testid ან data-test ატრიბუტები არ მოიძებნა.
რადგან ეს ატრიბუტები ამ ელემენტებზე რეალურად არ არსებობს, getByTestId() გამოყენებული არ არის.