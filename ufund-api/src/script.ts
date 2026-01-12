function createNeedElement(
	need_name: string,
	need_price: number,
	need_description: string
): HTMLElement {
	const needElement = document.createElement('div');
	needElement.classList.add('need','item');

	const nameElement = document.createElement('h3');
	nameElement.textContent = need_name;
	needElement.appendChild(nameElement);

	const priceElement = document.createElement('p');
	priceElement.classList.add('price');
	priceElement.textContent = `$${need_price.toFixed(2)}`;
	needElement.appendChild(priceElement);

	const descriptionElement = document.createElement('p');
	descriptionElement.classList.add('description');
	descriptionElement.textContent = need_description;
	needElement.appendChild(descriptionElement);

	const actionsDiv = document.createElement('div');
	actionsDiv.classList.add('actions');

	const addQuantityInput = document.createElement('input');
	addQuantityInput.type = 'number';
	addQuantityInput.value = '1';
	addQuantityInput.min = '1';
    addQuantityInput.setAttribute('onKeyDown','return false');
	actionsDiv.appendChild(addQuantityInput);

	const addButton = document.createElement('button');
	addButton.textContent = 'Add';
	actionsDiv.appendChild(addButton);

	needElement.appendChild(actionsDiv);

	addButton.addEventListener('click', () => {
		const quantity = parseInt(addQuantityInput.value);
		addToBasket(need_name, need_price, need_description, quantity);
	});

	return needElement;
}

function addToBasket(
	need_name: string,
	need_price: number,
	need_description: string,
	quantity: number
): void {
	const basketContainer = document.getElementById('basket-container');
	const totalPriceElement = document.getElementById('total-price');

	if (!basketContainer || !totalPriceElement) {
		console.error('Basket container or total price element not found!');
		return;
	}

	let existingItem = Array.from(basketContainer.children).find((item) => {
		return item.querySelector('h3')?.textContent === need_name;
	});

	if (existingItem) {
		const quantityElement = existingItem.querySelector('.quantity');
		if (quantityElement) {
			let currentQuantity = parseInt(quantityElement.textContent || '0');
			currentQuantity += quantity;
			quantityElement.textContent = currentQuantity.toString();
			const removeQuantityInput =
				existingItem.querySelector('.remove-quantity');
			if (
				removeQuantityInput &&
				removeQuantityInput instanceof HTMLInputElement
			)
				removeQuantityInput.max = currentQuantity.toString();
		}
	} else {
		const basketItem = document.createElement('div');
		basketItem.classList.add('basket-item','item');

		const nameElement = document.createElement('h3');
		nameElement.textContent = need_name;
		basketItem.appendChild(nameElement);

		const priceElement = document.createElement('p');
		priceElement.classList.add('price');
		priceElement.textContent = `$${need_price.toFixed(2)}`;
		basketItem.appendChild(priceElement);

		const descriptionElement = document.createElement('p');
		descriptionElement.classList.add('description');
		descriptionElement.textContent = need_description;
		basketItem.appendChild(descriptionElement);

		const quantityElement = document.createElement('p');
		quantityElement.classList.add('quantity');
		quantityElement.textContent = quantity.toString();
		basketItem.appendChild(quantityElement);

		const actionsDiv = document.createElement('div');
		actionsDiv.classList.add('actions');

		const removeQuantityInput = document.createElement('input');
		removeQuantityInput.classList.add('remove-quantity');
		removeQuantityInput.type = 'number';
		removeQuantityInput.value = '1';
		removeQuantityInput.min = '1';
		removeQuantityInput.max = quantity.toString();
        removeQuantityInput.setAttribute('onKeyDown','return false');
		actionsDiv.appendChild(removeQuantityInput);

		const removeButton = document.createElement('button');
		removeButton.textContent = 'Remove';
		actionsDiv.appendChild(removeButton);

		basketItem.appendChild(actionsDiv);

		removeButton.addEventListener('click', () => {
			const removeQuantity = parseInt(removeQuantityInput.value);
			let currentQuantity = parseInt(quantityElement.textContent || '0');
			currentQuantity -= removeQuantity;

			if (currentQuantity <= 0) {
				basketContainer.removeChild(basketItem);
			} else {
				quantityElement.textContent = currentQuantity.toString();
				removeQuantityInput.max = currentQuantity.toString();
				removeQuantityInput.value = Math.min(
					parseInt(removeQuantityInput.value),
					currentQuantity
				).toString();
			}
			updateTotalPrice();
		});

		basketContainer.appendChild(basketItem);
	}

	updateTotalPrice();
}

function updateTotalPrice(): void {
	const basketContainer = document.getElementById('basket-container');
	const totalPriceElement = document.getElementById('total-price');

	if (!basketContainer || !totalPriceElement) {
		console.error('Basket container or total price element not found!');
		return;
	}

	let totalPrice = 0;
	Array.from(basketContainer.children).forEach((item) => {
		const priceElement = item.querySelector('p.price');
		const quantityElement = item.querySelector('.quantity');

		if (priceElement && quantityElement) {
			const price = parseFloat(
				priceElement.textContent?.replace('$', '') || '0'
			);
			const quantity = parseInt(quantityElement.textContent || '0');
			totalPrice += price * quantity;
		}
	});

	totalPriceElement.textContent = `Total: $${totalPrice.toFixed(2)}`;
}

function clearBasket(): void {
	const basketContainer = document.getElementById('basket-container');
	if (basketContainer) {
		basketContainer.innerHTML = '';
		updateTotalPrice();
	} else {
		console.error('Basket container not found!');
	}
}

document
	.getElementById('checkout-button')
	?.addEventListener('click', clearBasket);

const needsContainer = document.getElementById('needs-container');
if (needsContainer) {
	const need1 = createNeedElement(
		'Naloxone 2ct',
		34.99,
		'used to save opioid addicts from overdose.'
	);
	const need2 = createNeedElement(
		'Pure Ethyl Alcohol 1L',
		31.99,
		'necessary to prevent lethal withdrawal from alcoholism'
	);
	const need3 = createNeedElement(
		'Perscription Drug Contribution',
		10.0,
		'help purchase perscription drugs'
	);
	needsContainer.appendChild(need1);
	needsContainer.appendChild(need2);
	needsContainer.appendChild(need3);
} else {
	console.error('Needs container not found!');
}
