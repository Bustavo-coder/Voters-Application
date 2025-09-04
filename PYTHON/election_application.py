from random import randint
voters_data_base = []
candidate_data_base = []
voters_card_database = []
def validate_number_input(user_input):
	if not(user_input.isdigit()) or user_input < '0' :
		while True :
			if user_input.isdigit() and user_input > '0':
				print('Correct')
				break
			else :
				print('Invalid input has to be a valid positive Integers')
			user_input = input('Enter Input Again\n')
	return user_input

def validate_string_input(user_input):
	if len(user_input) < 5 or not(user_input.isalpha()):
		while True :
			if len(user_input) >= 5 and user_input.isalpha():
				print('Valid Input')
				break
			else : print("Invalid Input Must Have a minmum of 5 letters and contains Only Alphabeth")
			user_input = input('Enter Input\n')
	return user_input
def generate_random_svn():
	user_voters_no = randint(20000,50000)
	result = "Invalid Input"
	while(True):
		if user_voters_no not in voters_card_database:
			voters_card_database.append(user_voters_no)
			break
		else :  randint(20000,50000)
	return user_voters_no
def create_dict_for_voters():
	user_dict = {}
	user_name = input("Enter Your Name\n")

	user_name = validate_string_input(user_name)
	user_dict['Name'] = user_name

	user_age = input("Enter Your age\n")
	user_age = validate_number_input(user_age)
	user_dict['age'] = user_age

	random_card_no = generate_random_svn()
	print(random_card_no)
	user_dict['user_card_no'] = random_card_no
	returnStament = "null"
	if user_dict['age'] >= '18' :
		voters_data_base.append(user_dict)
		returnStament = f'Your Voters Card Number is {user_dict['user_card_no']}'
	else : returnStament = "Your Are Not Elligible To Vote"
	return returnStament


def validate_candidate_card(input):
	new_input = int(input)
	return new_input>= 1000 and new_input <= 5000

def creat_dict_for_candidates():
	candidate_dict = {}
	username = input("Enter Your Name\n")
	username = validate_string_input(username)
	candidate_dict['Name'] = username

	user_age = input("Enter Your age\n")
	user_age = validate_number_input(user_age)
	candidate_dict['age'] = user_age

	party_name_database = []
	party_name = input("Enter Your Party Name\n")
	party_name = validate_string_input(party_name)
	if party_name not in party_name_database :
		candidate_dict['PartyName'] = party_name.lower()
	else : print('Invalid Party')

	candidate_card_no = input("Enter Your voters card\n")
	candidate_card_no = validate_number_input(candidate_card_no)
	is_validate = validate_candidate_card(candidate_card_no)

	candidate_dict['Votes'] =  0

	returnStatment = 0
	if user_age >= '40' and is_validate:
		candidate_data_base.append(candidate_dict)
		returnStatment = 'Succes'
	else : returnStatment = 'Not Elligible To Register'

	return returnStatment

def create_polling_both():
	for index ,candiates in enumerate(candidate_data_base):
		for candidate_info in candidate_data_base[index]:
			if candidate_info == 'Name' or candidate_info == 'PartyName':
				print(candidate_info ,":", end = " ")
				print(candidate_data_base[index][candidate_info]) 

def validate_voter_card_no():
	voter_card_no = input('Enter Your Voters Card\n')
	voter_card_no = int(validate_number_input(voter_card_no))
	return voter_card_no in voters_card_database
def cast_vote():
	is_validated = validate_voter_card_no()
	print(is_validated)
	if is_validated :
		vote = input('Enter The Party You wish to vote for')
		vote = validate_string_input(vote)
		for index ,candiates in enumerate(candidate_data_base):
			if vote == candidate_data_base[index]['PartyName']:
				candidate_data_base[index]['Votes'] += 1
	else : print("Invalid Voters Card")

def eletion_count():
	highest = 0
	highestPosition = 0
	for index ,candiates in enumerate(candidate_data_base):
		for candidate_info in candidate_data_base[index]:
			if  candidate_data_base[index]['Votes'] > highest:
				highest = candidate_data_base[index]['Votes']
			if highest == candidate_data_base[index]['Votes'] :
				highestPosition =  candidate_data_base[index]
	return highestPosition
				
def display_menu():
	display = """	Welcome To Inec Portal.
		Reform the Nation in. Truth Justice and Equity
		1.>>> To Register Candidate
		2.>>> To Get Your Pvc(Register to get Voters)
		3.>>> Cast Your Vote
		4.>>>> Election Result
		0.>>>> To Break """
	return display
def main():
	while True :
		print(display_menu())
		user_option = input("Choose From The Options\n")
		match user_option :
			case '1' :
				print(creat_dict_for_candidates())
			case '2':
				print(create_dict_for_voters())
			case '3':
				if len(candidate_data_base) >= 2 :
					create_polling_both()
					validate_voter_card_no()
					cast_vote()
				else : print('Registation Are Ongoing')
			case '4' : print(eletion_count())
			case '0' : break
			case _ : print("Invalid Input")
main()
			
					
				
	
	
	











	
	
		