package local.domain

import org.jooq.SQLDialect
import org.jooq.impl.DSL
import java.sql.DriverManager

class Main : Runnable {

    override fun run() {
        val connection = DriverManager.getConnection("jdbc:h2:mem:test", "sa", "")
        val ctx = DSL.using(connection, SQLDialect.H2)
        val init = """
<information_schema>
    <schemata>
        <schema>
            <schema_name>DEFAULT</schema_name>
            <comment></comment>
        </schema>
    </schemata>
    <tables>
        <table>
            <table_schema>DEFAULT</table_schema>
            <table_name>T1</table_name>
            <table_type>BASE TABLE</table_type>
            <comment></comment>
        </table>
        <table>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <table_type>VIEW</table_type>
            <comment></comment>
        </table>
    </tables>
    <views>
        <view>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <view_definition>CREATE VIEW "VW_T1" AS SELECT "ID", "STR" FROM "DEFAULT"."T1"</view_definition>
        </view>
    </views>
    <columns>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>T1</table_name>
            <column_name>ID</column_name>
            <data_type>int</data_type>
            <ordinal_position>1</ordinal_position>
            <is_nullable>false</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>T1</table_name>
            <column_name>STR</column_name>
            <data_type>clob</data_type>
            <ordinal_position>2</ordinal_position>
            <is_nullable>false</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <column_name>ID</column_name>
            <data_type>int</data_type>
            <ordinal_position>1</ordinal_position>
            <is_nullable>true</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
        <column>
            <table_schema>DEFAULT</table_schema>
            <table_name>VW_T1</table_name>
            <column_name>STR</column_name>
            <data_type>clob</data_type>
            <ordinal_position>2</ordinal_position>
            <is_nullable>true</is_nullable>
            <column_default></column_default>
            <comment></comment>
            <hidden>false</hidden>
            <readonly>false</readonly>
        </column>
    </columns>
</information_schema>
        """.trimIndent()

        val initial = ctx.meta(init)
        ctx.meta().filterSchemas { it.name == "DEFAULT" }.migrateTo(initial).executeBatch()
        require(ctx.meta().filterSchemas { it.name == "DEFAULT" }.migrateTo(initial).queries().size == 0)
    }
}

fun main() {
    Main().run()
}
