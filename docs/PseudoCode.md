Project 4 PseudoCode

TileType
    Enum of different types of tiles. Property, Jail, Community Chest, etc.

Tile
    Class that represents a Tile, each tile has a name, a type, and a count of how many times it was landed on
    When a player lands on it

Board
    Represents a Monopoly board using an Array of Tiles
    Create the Chance and Community Chest decks and shuffle them

    Draw a card:
        If the deck is empty, put the discard pile back in and shuffle
        Take the top card off the deck

    Discard a card:
        discard the drawn card

    Track a landing:
        Wrap the position so it stays between 0 and 39
        Add 1 to that space's landing count

    Track a turn:
        Add 1 to the total turn count

Player
    The player can hold one Chance and one Community Chest
    Get Out of Jail Free card 

    Roll dice:
        Roll two six-sided dice and add them

    Jail strategy A (always get out right away):
        Use a Get Out of Jail Free card if you have one
        Otherwise pay $50
        Leave jail

    Jail strategy B (try not to pay):
        Try to roll doubles to leave jail
        If you have a Get Out of Jail Free card, use it
        If you've already been in jail for 3 turns, pay $50 and leave
        
Driver
  Runs the game. Creates a board and player and takes turns

      will store simulation results
