package il.ac.tau.cs.software1.starfleet.model;


import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;

public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> sortedShips = new ArrayList<>(fleet);
		Collections.sort(sortedShips, new Comparator<Spaceship>() {
			@Override
			public int compare(Spaceship ship1, Spaceship ship2) {
				// The ships are swapped where the order is descending
				int result = Integer.compare(ship2.getFirePower(), ship1.getFirePower());
				if (result == 0) {
					result = Integer.compare(ship2.getCommissionYear(), ship1.getCommissionYear());
				}
				if (result == 0) {
					result = ship1.getName().compareTo(ship2.getName());
				}
				return result;
			}
		});
		List<String> descriptions = new ArrayList<>();
		for (Spaceship ship : sortedShips) {
			descriptions.add(ship.toString());
		}
		return descriptions;
	}
	
	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
	Map<String, Integer> instancesPerClass = new HashMap<>();
	for (Spaceship ship : fleet) {
		String className = ship.getClass().getSimpleName();
		instancesPerClass.put(className, instancesPerClass.getOrDefault(className, 0) + 1);
	}
	return instancesPerClass;
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
	int totalCost = 0;
	for (Spaceship ship : fleet) {
		totalCost += ship.getAnnualMaintenanceCost();
	}
	return totalCost;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
	Set<String> weaponNames = new HashSet<>();
	for (Spaceship ship : fleet) {
		if (ship instanceof myBattleShip) {
			for (Weapon weapon : ((myBattleShip) ship).getWeapon()) {
				weaponNames.add(weapon.getName());
			}
		}
	}
	return weaponNames;
}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float) sumOfAges / numberOfOfficers;
	}

	private static Officer getHighestRankingOfficer(Spaceship ship) {
		Officer highestOfficer = null;
		for (CrewMember crewMember : ship.getCrewMembers()) {
			if (crewMember instanceof Officer) {
				Officer officer = (Officer) crewMember;
				if (highestOfficer == null || officer.getRank().compareTo(highestOfficer.getRank()) > 0) {
					highestOfficer = officer;
				}
			}
		}
		return highestOfficer;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> highestOfficers = new HashMap<>();
		for (Spaceship ship : fleet) {
			Officer highestOfficer = getHighestRankingOfficer(ship);
			if (highestOfficer != null) {
				highestOfficers.put(highestOfficer, ship);
			}
		}
		return highestOfficers;
	}


	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> officersPerRank = new HashMap<>();
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					OfficerRank rank = ((Officer) crewMember).getRank();
					officersPerRank.put(rank, officersPerRank.getOrDefault(rank, 0) + 1);
				}
			}
		}

		List<Map.Entry<OfficerRank, Integer>> sortedRanks = new ArrayList<>(officersPerRank.entrySet());
		Collections.sort(sortedRanks, new Comparator<Map.Entry<OfficerRank, Integer>>() {
			@Override
			public int compare(Map.Entry<OfficerRank, Integer> entry1, Map.Entry<OfficerRank, Integer> entry2) {
				int result = entry1.getValue().compareTo(entry2.getValue());
				if (result == 0) {
					result = entry1.getKey().compareTo(entry2.getKey());
				}
				return result;
			}
		});
		return sortedRanks;
	}
}
