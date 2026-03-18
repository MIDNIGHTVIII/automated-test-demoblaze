Feature: Demoblaze Test
    Feature for Demoblaze test

#PRODUCT STORE
#TC-001
    Scenario: customer click products name to read full details
        Given customer entered products store page
        When customer click product name to read full details
        Then customer should navigate to products details page
#TC-002
    Scenario: customer click next button to see more products
        Given customer entered products store page
        When customer click next button to see more products
        Then display should next products
#TC-003
    Scenario: customer click previous button to see previous products
        Given customer entered products store page
        When customer click previous button to see previous products
        Then display should previous products

#CONTRACT FUNCTION
#TC-004
    Scenario: customer field contact infomation and cliclk send message
        Given customer entered products store page
        And customer clicked Contact button
        When customer field contact "test@gmail.com" "testuser" "test message" infomation and cliclk send message
        Then message should be send
#TC-005
    Scenario Outline: customer field some contact infomation and cliclk send message
        Given customer entered products store page
        And customer clicked Contact button
        When customer field some contact "<email>" "<name>" "<message>" infomation and cliclk send message
        Then message should not send
        Examples:
        | email | name | message |
        | test@gmail.com |  | test message |
        |  |  |  |
        |  |  | test message |
#TC-006
    Scenario: customer click close button
        Given customer entered products store page
        And customer clicked Contact button
        When customer click close button
        Then new message should hidden

#CATEGORIES FUNCTION
#TC-007
    Scenario: customer click phones category button
        Given customer entered products store page
        When customer click phones button
        Then display should show only phones product
#TC-008
    Scenario: customer click laptops category button
        Given customer entered products store page
        When customer click laptops button
        Then display should show only laptops product
#TC-009
    Scenario: customer click monitors category button
        Given customer entered products store page
        When customer click monitors button
        Then display should show only monitors product

#PRODUCT DETAILS PAGE
#TC-010
    Scenario: customer click add product to cart
        Given customer entered products store page
        And customer clicked product name
        When customer click add to cart button
        Then display should show product added massage

#CART PAGE
#TC-011
    Scenario: customer click delete needless product
        Given customer entered products store page
        And customer added product to cart
        And customer clicked cart button
        When customer click delete needless product
        Then the product should be remove
#TC-012
    Scenario: customer check total amount
        Given customer entered products store page
        And customer added three product to cart
        And customer clicked cart button
        Then total amount should cacutalte correctly
#TC-013
    Scenario: customer field valid information and purchase
        Given customer entered products store page
        And customer added three product to cart
        And customer clicked cart button
        And customer clicked place order button
        When customer field valid "testuser" "USA" "LA" "5325 0475 3967 0180" "02" "29" information and purchase
        Then display should show purshase complete
#TC-014
    Scenario: customer field invalid credit card information and purchase
        Given customer entered products store page
        And customer added three product to cart
        And customer clicked cart button
        And customer clicked place order button
        When customer field invalid "testuser" "USA" "LA" "testcredit card" "XX" "XX" credit card information and purchase
        Then display should show credit card error message
#TC-015
    Scenario Outline: customer field some information and purchase
        Given customer entered products store page
        And customer added three product to cart
        And customer clicked cart button
        And customer clicked place order button
        When customer field some "<name>" "<country>" "<city>" "<creditCard>" "<month>" "<year>" information and purchase
        Then display should show miss request information error message
        Examples:
        | name | country | city | creditCard | month | year |
        | testuser |  |  | 5325 0475 3967 0180 | 02 | 29 |
        |  | USA | New York | 5325 0475 3967 0180 | 02 | 29 |
        |  | USA | New York |  | 02 | 29 |
        |  |  |  |  |  |  |