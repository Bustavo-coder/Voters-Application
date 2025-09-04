import unittest
import election_application

class TestFuctionValidateIntegerInput(unittest.TestCase):
	def test_that_valid_input_return_correct_result_with_2(self):
		result = election_application.validate_number_input('2')
		self.assertTrue(result, '2')
	def test_that_return_correct_input_using_negative_number(self):
		result = election_application.validate_number_input('-1')
		self.assertEqual(result,'1')

	
class TestFuntionValidateInputOfAlphabethString(unittest.TestCase):
	def test_that_validate_peforms_correct_action_if_called_with_qustion_marks(self):
		result = election_application.validate_string_input("????")
		self.assertEqual(result , "Adeyemi")
class TestFunctionCheckGenerateRandomSvn(unittest.TestCase):
	def test_function_returns_valid_result(self):
		result = election_application.generate_random_svn()
		self.assertEqual(result , "Added Succesfully")



class TestFuctionCreatDictforvoters(unittest.TestCase):
	def test_that_create_dict_returns_correct_result_with_inelligible_age(self):
		result = election_application.create_dict_for_voters()
		self.assertEqual(result,"Your Are Not Elligible To Vote")

class TestFunctionValidateVotersCardInput(unittest.TestCase):
	def test_function_validate_voters_card_is_valid(self):
		result =  election_application.validate_candidate_card(2000)
		self.assertTrue(result)
	def test_function_validate_voters_returns_correct_result_if_called_with_wrong_input_greater_than_expected(self):
		result =   election_application.validate_voter_card_no(20000)
		self.assertFalse(result)
	def test_function_validate_voters_returns_correct_result_if_called_with_wrong_input_lower_than_expected(self):
		result =   election_application.validate_voter_card_no(200)
		self.assertFalse(result)

class TestFunctionCreateDataForCandidate(unittest.TestCase):
	def test_that_creats_dict_for_user_returns_not_elligbe_if_called_with_an_invalid_age(self):
		result = election_application. creat_dict_for_candidates()
		self.assertEqual(result , 'Not Elligible To Register')

class TestFunctionValidateVotersCard(unittest.TestCase):
	def test_that_validate_returns_correct_result(self):
		result = election_application.validate_voter_card_no()
		self.assertFalse(result)
	
	
		