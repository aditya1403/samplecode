package com.company.app.mainetl.business.model;

import com.netfective.bluage.gapwalk.datasimplifier.configuration.Configuration;
import com.netfective.bluage.gapwalk.datasimplifier.data.RecordAdaptable;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Elementary;
import com.netfective.bluage.gapwalk.datasimplifier.data.structure.Group;
import com.netfective.bluage.gapwalk.datasimplifier.entity.ElementaryRangeReference;
import com.netfective.bluage.gapwalk.datasimplifier.entity.RecordEntity;
import com.netfective.bluage.gapwalk.datasimplifier.metadata.type.ZonedType;
/**
 * Data simplifier entity WsBonus.
 * 
 * <p>About 'wsBonus' field, <br>
 * </p>
 * 
 * @see RecordEntity
 */
public class WsBonus extends RecordEntity {

	private final Group root = new Group(getData()); 
	private final Elementary wsBonus = new Elementary(root,new ZonedType(5, 0, false),Integer.valueOf("0"));
	
	/**
	 * Instantiate a new WsBonus with a default record.
	 * @param configuration the configuration
	 */
	public WsBonus(Configuration configuration) {
		super(configuration);
		setupRoot(root);
	}

	/**
	 * Instantiate a new WsBonus bound to the provided record.
	 * @param configuration the configuration
	 * @param record the existing record to bind
	 */
	public WsBonus(Configuration configuration, RecordAdaptable record) {
		super(configuration);
		setupRoot(root, record);
	}

	/**
	 * Gets the reference for attribute wsBonus.
	 * @return the wsBonus attribute reference
	 */
	public ElementaryRangeReference getWsBonusReference() {
		return wsBonus.getReference();
	}

	/**
	 * Getter for wsBonus attribute.
	 * @return wsBonus attribute
	 */
	public int getWsBonus() {
		return wsBonus.getValue();
	}

	/**
	 * Setter for wsBonus attribute.
	 * @param wsBonus the new value of wsBonus
	 */
	public void setWsBonus(int wsBonus) {
		this.wsBonus.setValue(wsBonus);
	}
}
