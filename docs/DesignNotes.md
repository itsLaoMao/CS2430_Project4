# Project 4 – Design Notes

## Data Structures
- **Board is an int[ ]** `Tile[40]` The board never changes size, so an array is better than a list.
- **Landing counts as an `int[40]`:** `Board.landingCounter` is indexed the same way as `tiles`, we use parallel arrays to keep track of how many times a tile was landed on.
- **Card decks are `ArrayLists` of `Enums`:** Chance and Community Chest cards are enum values. Each deck has a draw list and a discard list. Cards are drawn from the end of the list

## Invariants
- **Positions are always in 0–39:** every index goes through `checkBound()`, which wraps it to avoid arrayoutofbounds errors.
- **A card is in exactly one place:** the draw pile, the discard pile, or a player's hand (Get Out of Jail Free). The discard pile is shuffled back into the deck only when the deck is empty.
- **One jail card of each type per player:** `Player` holds two booleans. Adding a second card of the same type throws an exception.

## Assumptions
- **Landings and turns are counted separately:** one turn can produce several landings (a roll, then a card that moves the player), so `trackPlayerTurn()` and `trackPlayerLanding()` are separate counters.
- **Money is not modeled:** the simulation only tracks movement. Paying $50 to leave jail is represented by returning `true` from the exit strategy, not by changing a balance.

## Tradeoffs
- **Two jail strategies:** Strategy A always leaves jail immediately (fewer turns in jail but costs more money). Strategy B uses cards, then tries rolling doubles, then pays after 3 failed turns (saves money but keeps the player in jail longer).

