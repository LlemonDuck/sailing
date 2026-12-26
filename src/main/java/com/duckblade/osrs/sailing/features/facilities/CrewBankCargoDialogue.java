package com.duckblade.osrs.sailing.features.facilities;

import java.util.regex.Pattern;
import net.runelite.api.ChatMessageType;
import net.runelite.client.util.Text;

/**
 * Follows the dialogue of a crewmate on the dock moving the cargo hold's contents to the bank.
 * The game doesn't send the hold's contents when this happens, so the dialogue is the only signal.
 * <p>
 * A message box announces the attempt, then the crewmate says how it went, in their own words.
 */
class CrewBankCargoDialogue
{

	// "Your crew start moving the contents of the cargo hold..."
	// "[...] you manage to get Jenkins to help bank the contents of your cargo hold...." (without a ghostspeak amulet)
	private static final Pattern STARTED = Pattern.compile("(?:start moving|help bank) the contents of (?:the|your) cargo hold");

	// "The bank won't take anything from your cargo hold at the moment."
	// "They didn't take anything from your cargo hold."
	private static final Pattern BANK_FULL = Pattern.compile("(?:won't|didn't) take anything");

	// the reply follows by itself 7 to 9 ticks after the message box, anything later is another conversation
	private static final int MAX_REPLY_TICKS = 20;

	private static final int NEVER = -1;

	private int startedTick = NEVER;

	/**
	 * @return true if this message means the hold has just been emptied into the bank
	 */
	boolean isEmptied(ChatMessageType type, String message, int tick)
	{
		String text = Text.sanitizeMultilineText(message);
		if (type == ChatMessageType.MESBOX && STARTED.matcher(text).find())
		{
			startedTick = tick;
			return false;
		}

		if (type != ChatMessageType.DIALOG || startedTick == NEVER)
		{
			return false;
		}

		boolean inTime = tick - startedTick <= MAX_REPLY_TICKS;
		startedTick = NEVER;
		return inTime && !BANK_FULL.matcher(text).find();
	}

	void reset()
	{
		startedTick = NEVER;
	}

}
