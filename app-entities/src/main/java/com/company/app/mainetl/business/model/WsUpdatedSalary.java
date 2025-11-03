package com.company.app.mainetl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsUpdatedSalary.
 * 
 * <p>About 'wsUpdatedSalary' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsUpdatedSalary extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsUpdatedSalary = new Elementary(root,new ZonedType(5, 0, false));
	
	/**
	 * Instantiate a new WsUpdatedSalary with a default record.
	 * @param configuration the configuration
	 */
	public WsUpdatedSalary(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsUpdatedSalary bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsUpdatedSalary(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsUpdatedSalary.
	 * @return the wsUpdatedSalary attribute reference
	 */
	public ElementaryRangeReference getWsUpdatedSalaryReference() {
		return wsUpdatedSalary.getReference();
	}

	/**
	 * Getter for wsUpdatedSalary attribute.
	 * @return wsUpdatedSalary attribute
	 */
	public int getWsUpdatedSalary() {
		return wsUpdatedSalary.getValue();
	}

	/**
	 * Setter for wsUpdatedSalary attribute.
	 * @param wsUpdatedSalary the new value of wsUpdatedSalary
	 */
	public void setWsUpdatedSalary(int wsUpdatedSalary) {
		this.wsUpdatedSalary.setValue(wsUpdatedSalary);
	}
}
