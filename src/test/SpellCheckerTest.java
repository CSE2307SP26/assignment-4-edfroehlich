package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	@Test
	void testGetNumberOfWordsEmpty() {
		//1. Create object to be tested
		SpellChecker checker = new SpellChecker();

		//2. Call method being tested
		int words = checker.getNumberOfWords();

		//3. Use assertions to validate
		assertEquals(0, words);
	}

	@Test
	void testGetNumberOfWordsNonEmpty() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");

		int words = checker.getNumberOfWords();

		assertEquals(1, words);
	}

	@Test
	void testGetNumberOfWordsDuplicateWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		checker.addWord("hello");

		int words = checker.getNumberOfWords();

		assertEquals(1, words);
	}

	@Test
	void testCheckSpellingCorrect() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");

		boolean correct = checker.checkSpelling("hello");

		assertTrue(correct);
	}

	@Test
	void testCheckSpellingIncorrect() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");

		boolean correct = checker.checkSpelling("helo");

		assertFalse(correct);
	}

	@Test
	void testCheckSpellingUppercase() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");

		boolean correct = checker.checkSpelling("hElLo");

		assertTrue(correct);
	}

	@Test
	void testSuggestCorrectWordIncorrectlySpelled() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		checker.addWord("bank");
		checker.addWord("train");
		checker.addWord("barn");

		String suggestedWord = checker.suggestCorrectWord("bamk");

		assertEquals("bank", suggestedWord);
	}

	@Test
	void testSuggestCorrectWordCorrectlySpelled() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		checker.addWord("bank");
		checker.addWord("train");
		checker.addWord("barn");

		String suggestedWord = checker.suggestCorrectWord("barn");

		assertEquals("barn", suggestedWord);
	}

	//The spell checker should fail to suggest a correctly spelled word for
	//a string that is not alphabetically close to any of the words in the spell checker.
	@Test
	void testSuggestCorrectWordGibberish() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		checker.addWord("bank");
		checker.addWord("train");
		checker.addWord("barn");

		String suggestedWord = checker.suggestCorrectWord("abjdle");

		assertNull(suggestedWord);
	}

	//If you attempt to add a multi-word string as a wordinto the spell checker, 
	//it should add both/all words in the string as new words
	@Test
	void testGetNumberOfItemsMultiWordString() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello there");

		int words = checker.getNumberOfWords();

		assertEquals(2, words);
	}

	}


