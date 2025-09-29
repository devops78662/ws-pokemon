Feature: Consultar Pokemon
  Como consumidor del servicio
  Quiero consultar datos de un pokemon
  Para obtener su información básica

  Scenario: Obtener nombre por SOAP (simulado)
    Given el pokemon "pikachu" existe
    When consulto su nombre
    Then debe ser "pikachu"

  Scenario Outline: Consultar atributos básicos
    Given el pokemon "<nombre>" existe
    When busco el pokemon "<nombre>"
    Then su id debe ser <id>
    And su baseExperience debe ser <base>
    And debe tener la habilidad "<habilidad>"
    Examples:
      | nombre    | id | base | habilidad |
      | pikachu   | 25 | 112  | static    |
      | charizard | 6  | 240  | blaze     |

  Scenario: Pokemon sin items
    Given el pokemon "bulbasaur" existe
    When busco el pokemon "bulbasaur"
    Then su id debe ser 1
    And no debe tener items

  Scenario: Pokemon con item
    Given el pokemon "charizard" existe
    When busco el pokemon "charizard"
    Then su id debe ser 6
    And debe tener el item "charcoal"