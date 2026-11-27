# Changelog

## 0.58.0

- Give the Basalt Scute and Crawler Plate Heat Tile alternatives matching 5×5
  Nether Table and mechanical layouts, producing two each.
- Remove Ferrotitanium Stabilizer and Fuel Tank crafting.
- Restore Calcite, Basalt and Enlightenment Item Bowls. Calcite and Basalt
  bowls use ordinary crafting with Glowstone.
- Replace both Air Filter recipes with 4×3 mechanical layouts and fill the
  Compressor's four corners with Iron Sheets.
- Order C3's dragon drops as Blood, Scales, Flesh, then Heart, retaining their slots.

## 0.57.0

- Add captured Nether Table rocket-component recipes, with mechanical alternatives
  for Heat Tile and Nose Cone; preserve later material variants.
- Move the Lunar Rocket Cabin to a Tier II H-forge ritual.
- Gate Digital Miner crafting at the 7x7 End Table and add its quest above
  Enriched Thermonuclear.
- Explain the Mechanical Adapter controller-plus-core assembly in its tooltip
  and when interacting with an unassembled controller.

## 0.56.1

- Defer Emendatus Enigmatica registry lookups until data generation, after mod
  registration, fixing startup crashes caused by concurrent registry mutation.

## 0.56.0

- Restore native Machine Core assembly for the Augmentation Center and migrate
  existing Copper-based core parts.
- Assemble one Mechanical Adapter controller with one Machine Core; retain the
  core tier on dismantling and use a one-block controller item model.
- Charge through linked rear corner cores, connect shafts already running when
  assembly completes, and expose the rotating shaft inserts.

## 0.55.1

- Remove the obsolete Pocket Dimension H-forge ritual that prevented world loading
  after its result item was retired.

## 0.55.0

- Replace Pocket Dimension and Pocket Watch travel with C3's Unbound lunar/station
  quest tree; add Unbound armor sets beside the existing God of War armor group.
- Apply selected Unbound optical-component, mechanical-wall and processing recipes.
  Raw Ilmenite smelts to Iron and uses Titanium's higher-processing chain, whose
  Centrifuge byproduct becomes Iron Specs. Retire the selected redundant machines.
- Extend Spectral Lab recognition and Ore Scanner bindings for the 42 selected
  ore families, with real-element references plus Ac and distinct ore/sample phases.
- Remove retired machine entries from the native Star Journal and reconnect it.
- Correct the Mechanical Adapter's placed-model property to `machine_assembled`.

## 0.54.0

- Add Bottle of Nothing, collected with a Glass Bottle in exposed Unbound vacuum,
  with faint animated particles approaching the cap.
- Retain Tharsite, Solerium and Corronium; replace the extra Plutonium family.
- Remove the repeated Adaptive Immune System tooltip sentence.
- Form the Mechanical Adapter from its controller and one Copper Casing; link
  hidden Copper core parts to the Augmentation Center and restore them on removal.
- Apply the approved dark Oritech palette, animated shaft inserts and held size.

## 0.53.1

- Keep Solerium, Corronium and cube-shaped Plutonium usable under Bertie
  Progression, with their native item/ore/block forms and licensed artwork.
- Restore Corronium/Solerium processing forms, slurries and recipes while keeping
  Desh, Neptunium and Tharsite retired. Corronium's former byproduct chain contracts to Eezo.
- Alias former Stellaris material IDs to the new entries for surviving saved
  stacks and blocks; Stellaris and its addons remain removed.

## 0.53.0

- Retire Stellaris and its dedicated addons, removing the five exclusive metal
  processing families, 45 custom items and ten slurry registrations.
- Preserve shared metals and fuels; remove obsolete processing routes and dust
  eligibility whose only ore provider was Stellaris.
- Add the charging/tool quest branches and one combined C3 Station Seed/emitter
  quest; remove Cybernetics' Electron Tube prerequisite while preserving live layouts.

## 0.52.1

- Resolve Forgified Fabric API's dynamic packet codec on newer NeoForge return
  branches, fixing Do a Barrel Roll configuration sync disconnects during world join.

## 0.52.0

- Add the two-input Create Mechanical Adapter and Copper Casing construction for
  the Augmentation Center; close its external RF charging and export routes.
- Replace Auto-Feeder with Adaptive Immune System for Unbound vacuum protection;
  exchange Living Fortress and Flight in the research tree.
- Apply the captured powered-tool, charging-station, Quantum Research Station
  and two Elytra recipes; move Mechanical Fusion Anvil to anvil compression.
- Use Titanium Sheets in Quantum Entangloporter and Fire Dragonsteel in
  thermonuclear production; accept either personal container in Chemical Oxidizer.
- Retire the two Rustic Gliders and Speed Booster; add the selected bulk/material
  quest links and relocate the selected entries while preserving live layouts.
- Keep End Remastered loot-codec aliases and owo's sided networking compatible
  with the NeoForge version required by Unbound.

## 0.51.0

- Repair the EMI Ponder button; add material-icon step navigation, name tooltips
  and angled previews through both EMI and the normal Ponder shortcut.
- Flatten Sentient Casing faces while retaining animated purple emissive materials.
- Move Arcane Anvil acquisition to Spirit Altar; add the captured Chemical Oxidizer
  and two-output Quantum Entangloporter crafts.
- Use Sculkium for thermonuclear production and Infused Alloy for both pigment
  machines; remove the five large-machine crafting shortcuts covered by Mini recipes.
- Add the chemical/fission/turbine/material quest branches, relocate Arcane Anvil
  to C2 and remove selected Buffs and already-integrated reference entries.
- Preserve manually arranged quest positions through guarded field-level updates.

## 0.50.0

- Add fifteen individual spatial Ponders, including five captured large-machine
  Miniaturization recipes with south-facing previews and distinct catalysts.
- Add animated Sentient Casing, the four-Projector craft and reusable Void Core
  in the Enderite recipe; update Heater, Nutritional and Planting crafts.
- Apply reviewed building/storage recipes, duplicate suppression and native
  recipe-schema fixes while preserving unresolved material choices.
- Withdraw selected Sculk shortcuts, Small Clumps, Crafting Tablet, unused
  spawner/fragment machines and AnvilCraft Oil; revise coal, discs and Time Warp.
- Extend Compact, heater and biological quest branches through guarded edits
  that retain existing positions and unrelated live quest properties.

## 0.49.0

- Add Giant Anvil and Miniaturization Wall routes, seven component-preserving
  machine recipes, and captured Device/Module/Quantum Core/Field recipes.
- Retire Farming only, retain 45³ Soaryn, remove Yumo CMP Reloaded from the pack,
  and withdraw Projector Dish/Base plus seven complete Powah machine families.
- Rework all 30 storage parts and the raw processor chain; rename Gravis ingots
  and Untreated Reinforced Carbon Sheet, whose craft now uses Diamonds.
- Add native EMI displays for the Miniaturization recipes and Giant Anvil Wall.
- Add End exploration/boss quest branches, Target Designator and bulk objectives;
  enlarge Cybernetics and move the unchanged Eye of Void craft to Sculk Table.


## 0.48.0

- Add Cybernetics/Safe recipes and quests and customize twelve research item costs.
- Add Empty Carbon Sheet refining, ore-dust Mineral Slurry and Colossal Iron
  centrifuging; revise Plating and Strange Matter routes.
- Retire Extras portable storage and alternate Clump/Duratium routes while
  preserving surviving machines and blocking Installer bypasses.
- Cycle Dragonsteel between Fire, Ice and Lightning through Anvil Collision.
