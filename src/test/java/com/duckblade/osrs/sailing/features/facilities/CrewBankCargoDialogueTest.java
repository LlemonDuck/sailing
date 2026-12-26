package com.duckblade.osrs.sailing.features.facilities;

import net.runelite.api.ChatMessageType;
import org.junit.Assert;
import org.junit.Test;

public class CrewBankCargoDialogueTest
{

	private static final String STARTED = "Your crew start moving the contents of the<br>cargo hold...";
	private static final String STARTED_JENKINS = "With a confusing mixture of flailing and hand gestures, you manage to get Jenkins to help bank the contents of your cargo hold....";
	private static final String JENKINS = "Cabin Boy Jenkins|Woooo wooo wooooo woooo.";
	private static final String SUCCESS = "Ex-Captain Siad|Job's done, Captain! Everything from your cargo<br>hold is now in your bank.";

	private final CrewBankCargoDialogue dialogue = new CrewBankCargoDialogue();
	private int tick = 100;

	@Test
	public void emptiesOnceWhenCrewmateReplies()
	{
		Assert.assertFalse(mesbox(STARTED));
		Assert.assertTrue(npc(SUCCESS));
		Assert.assertFalse(npc(SUCCESS));

		Assert.assertFalse(mesbox(STARTED_JENKINS));
		Assert.assertTrue(npc(JENKINS));
		Assert.assertFalse(npc(JENKINS));
	}

	@Test
	public void keepsContentsWhenBankIsFull()
	{
		Assert.assertFalse(mesbox(STARTED));
		Assert.assertFalse(npc("Jobless Jim|Bank be a dead fiddle 'n all that. They didn't take<br>anything from your cargo hold."));
		Assert.assertFalse(mesbox(STARTED));
		Assert.assertFalse(npc("Ex-Captain Siad|The bank won't take anything from your cargo hold at the moment. Damn bureaucrats..."));
	}

	@Test
	public void otherMessagesDoNotEndTheTransfer()
	{
		Assert.assertFalse(mesbox(STARTED));
		Assert.assertFalse(mesbox("Your inventory is too full to hold any more plundered salvage."));
		Assert.assertFalse(dialogue.isEmptied(ChatMessageType.PUBLICCHAT, "hello", tick));
		Assert.assertTrue(npc(SUCCESS));
	}

	@Test
	public void laterConversationIsNotTheReply()
	{
		Assert.assertFalse(mesbox(STARTED));
		tick += 50;
		Assert.assertFalse(npc("Banker|Good day, how may I help you?"));
	}

	private boolean mesbox(String message)
	{
		return dialogue.isEmptied(ChatMessageType.MESBOX, message, tick);
	}

	private boolean npc(String message)
	{
		tick += 9;
		return dialogue.isEmptied(ChatMessageType.DIALOG, message, tick);
	}

}
