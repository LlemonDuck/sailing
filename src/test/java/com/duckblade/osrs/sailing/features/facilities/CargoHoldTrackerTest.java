package com.duckblade.osrs.sailing.features.facilities;

import org.junit.Assert;
import org.junit.Test;

public class CargoHoldTrackerTest
{

	@Test
	public void recognisesFullMessages()
	{
		Assert.assertTrue(CargoHoldTracker.isCargoHoldFullMessage("Your crewmate on the salvaging hook cannot salvage as the cargo hold is full."));
		Assert.assertTrue(CargoHoldTracker.isCargoHoldFullMessage("The cargo hold is full. It has a max capacity of 160."));
		Assert.assertFalse(CargoHoldTracker.isCargoHoldFullMessage("Your inventory is too full to hold any more plundered salvage."));
	}

}
