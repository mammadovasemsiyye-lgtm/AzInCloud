@Home
  Feature: Home Page interactions
      I want  to interact with elements on the home page
      So that I can  navigate to different sections

    Scenario: Interact with slider and navigate through sections
      Given User is in the Home Page
      When User scrolls down the page
      Then User clicks "See More"button
      When User clicks on one of the product cards
      When User navigates back to the previous page
      When User clicks the "Upcoming Products" button
      When User clicks any product card
      When User returns to the homepage






