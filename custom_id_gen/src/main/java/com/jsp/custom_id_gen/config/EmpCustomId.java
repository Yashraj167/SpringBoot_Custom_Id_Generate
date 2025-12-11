package com.jsp.custom_id_gen.config;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class EmpCustomId implements IdentifierGenerator {

	@Override
	public Object generate(SharedSessionContractImplementor session, Object object) {
		String prefix="TCS";
		int suffix=0;
		JdbcConnectionAccess access = session.getJdbcConnectionAccess();
		try {
			Connection conn = access.obtainConnection();
			Statement st = conn.createStatement();
			
			String sql="select nextval('emp_id_seq')";
			ResultSet rs = st.executeQuery(sql);
			
			while(rs.next())
			{
				suffix=rs.getInt(1);
			}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return prefix+suffix;
	}

}
