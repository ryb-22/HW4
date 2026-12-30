package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;


public abstract class mySpaceShip implements Spaceship{

	private static final int BUILT_IN_FIRE_POWER = 10;

	private final String name;
	private final int commissionYear;
	private final float maximalSpeed;
	private final Set<? extends CrewMember> crewMembers;

	protected mySpaceShip(String name, int commissionYear, float maximalSpeed,
			Set<? extends CrewMember> crewMembers) {
		this.name = name;
		this.commissionYear = commissionYear;
		this.maximalSpeed = maximalSpeed;
		this.crewMembers = crewMembers;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public int getCommissionYear() {
		return commissionYear;
	}

	@Override
	public float getMaximalSpeed() {
		return maximalSpeed;
	}

	@Override
	public Set<? extends CrewMember> getCrewMembers() {
		return crewMembers;
	}

	@Override
	public int getFirePower() {
		return BUILT_IN_FIRE_POWER;
	}

	@Override
	public boolean equals(Object other) {
		if (this == other) {
			return true;
		}
		if (!(other instanceof mySpaceShip)) {
			return false;
		}
		return name.equals(((mySpaceShip) other).name);
	}

	@Override
	public int hashCode() {
		return name.hashCode();
	}

	// The lines that all the ships share. Subclasses add their own lines after them.
	@Override
	public String toString() {
		return getClass().getSimpleName()
				+ descriptionLine("Name", getName())
				+ descriptionLine("CommissionYear", getCommissionYear())
				+ descriptionLine("MaximalSpeed", getMaximalSpeed())
				+ descriptionLine("FirePower", getFirePower())
				+ descriptionLine("CrewMembers", getCrewMembers().size())
				+ descriptionLine("AnnualMaintenanceCost", getAnnualMaintenanceCost());
	}

	// One line of the description of a ship, including the \n that separates it from the previous line
	protected static String descriptionLine(String field, Object value) {
		return "\n\t" + field + "=" + value;
	}
}
