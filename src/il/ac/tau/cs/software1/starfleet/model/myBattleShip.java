package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myBattleShip extends mySpaceShip {

	private final List<Weapon> weapons;

	protected myBattleShip(String name, int commissionYear, float maximalSpeed,
			Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.weapons = weapons;
	}

	// The weapons that are installed on the ship
	public List<Weapon> getWeapon() {
		return weapons;
	}

	@Override
	public int getFirePower() {
		int firePower = super.getFirePower();
		for (Weapon weapon : weapons) {
			firePower += weapon.getFirePower();
		}
		return firePower;
	}

	// The sum of the costs of the weapons, before any discount
	protected int getWeaponsCost() {
		int cost = 0;
		for (Weapon weapon : weapons) {
			cost += weapon.getAnnualMaintenanceCost();
		}
		return cost;
	}

	@Override
	public String toString() {
		return super.toString() + descriptionLine("WeaponArray", weapons);
	}
}
